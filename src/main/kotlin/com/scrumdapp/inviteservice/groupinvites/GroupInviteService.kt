package com.scrumdapp.inviteservice.groupinvites

import com.scrumdapp.pkgs.errorhandling.mvc.exceptions.validation.ValidationException
import com.scrumdapp.pkgs.errorhandling.mvc.exceptions.validation.ValidationFieldError
import com.scrumdapp.inviteservice.common.AcceptInviteDto
import com.scrumdapp.inviteservice.common.CreateInviteDto
import com.scrumdapp.inviteservice.groupinvites.dto.GroupInviteResponse
import com.scrumdapp.inviteservice.encryption.EncryptionService
import com.scrumdapp.inviteservice.exceptions.InvalidPasswordException
import com.scrumdapp.inviteservice.exceptions.InviteNotFoundException
import com.scrumdapp.inviteservice.utils.localDateTimeOfString
import com.scrumdapp.passportplugin.jwt.PassportContent
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.ZoneId

@Service
class GroupInviteService(
    private val groupInviteSagaflow: GroupInviteSagaflow,
    private val groupInviteRepository: GroupInviteRepository,
    private val encryptionService: EncryptionService,
) {
    fun createGroupInvite(groupId: Long, dto: CreateInviteDto): GroupInviteResponse {
        val now = LocalDateTime.now(ZoneId.of("UTC"))
        val parsedTime = localDateTimeOfString(dto.expiresAt)

        if (parsedTime.isBefore(now) || parsedTime.isAfter(now.plusDays(7))) {
            throw ValidationException(
                listOf(
                    ValidationFieldError(
                        "expiresAt",
                        "errors.validation.expiresAt.invalid"
                    )
                )
            )
        }

        val passwordHash = encryptionService.encode(dto.password)
        val invite = dto.toEntity(groupId, passwordHash, parsedTime)
        val savedInvite = groupInviteRepository.save(invite)

        return savedInvite.toResponseDto()
    }

    fun getGroupInvites(groupId: Long): List<GroupInviteResponse> {
        return groupInviteRepository.findAllByGroupId(groupId).map { it.toResponseDto() }
    }

    fun getGroupInviteByToken(token: String, groupId: Long): GroupInviteResponse {
        val invite = groupInviteRepository.findByTokenAndGroupId(token, groupId)
        if (invite == null || !invite.isValid()) throw InviteNotFoundException()

        return invite.toResponseDto()
    }

    fun acceptGroupInvite(dto: AcceptInviteDto, groupId: Long) {
        val invite = groupInviteRepository.findByTokenAndGroupId(dto.token, groupId)
        if (invite == null || !invite.isValid()) throw InviteNotFoundException()
        if (!encryptionService.matches(dto.password, invite.passwordHash)) throw InvalidPasswordException()

        val userId = PassportContent.fromStaticSecurityContext().userId
        groupInviteSagaflow.execute(GroupInviteSagaData(userId, invite.groupId))
    }

    fun deleteGroupInvite(inviteId: Long) {
        val invite = groupInviteRepository.findById(inviteId)
            .orElseThrow { InviteNotFoundException() }
        groupInviteRepository.delete(invite)
    }
}