package com.scrumdapp.inviteservice.tribeinvites

import com.scrumdapp.errorhandling.mvc.exceptions.validation.ValidationException
import com.scrumdapp.errorhandling.mvc.exceptions.validation.ValidationFieldError
import com.scrumdapp.inviteservice.encryption.EncryptionService
import com.scrumdapp.inviteservice.exceptions.InvalidPasswordException
import com.scrumdapp.inviteservice.exceptions.InviteNotFoundException
import com.scrumdapp.inviteservice.common.AcceptInviteDto
import com.scrumdapp.inviteservice.common.CreateInviteDto
import com.scrumdapp.inviteservice.requests.groups.GroupServiceRequests
import com.scrumdapp.inviteservice.requests.tribes.TribeServiceRequests
import com.scrumdapp.inviteservice.tribeinvites.dto.TribeInviteResponse
import com.scrumdapp.inviteservice.utils.localDateTimeOfString
import com.scrumdapp.passportplugin.jwt.PassportContent
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.ZoneId

@Service
class TribeInviteService(
    private val tribeInviteRepository: TribeInviteRepository,
    private val encryptionService: EncryptionService,
    private val tribeServiceRequests: TribeServiceRequests,
    private val groupServiceRequests: GroupServiceRequests
) {

    fun getTribeInvites(tribeId: Long): List<TribeInviteResponse> {
        return tribeInviteRepository.findAllByTribeId(tribeId).map { it.toInviteResponse() }
    }

    fun getTribeInvite(token: String): TribeInviteResponse {
        val invite = tribeInviteRepository.findByToken(token)

        if (invite == null || !invite.isValid()) {
            throw InviteNotFoundException()
        } else {
            return invite.toInviteResponse()
        }
    }

    fun createTribeInvite(tribeId: Long, dto: CreateInviteDto): TribeInviteResponse {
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

        val hash = encryptionService.encode(dto.password)
        val invite = tribeInviteRepository.save(TribeInvite(tribeId, hash, parsedTime))
        return invite.toInviteResponse()
    }

    fun deleteTribeInvite(inviteId: Long) {
        tribeInviteRepository.deleteById(inviteId)
    }

    fun acceptTribeInvite(token: String, dto: AcceptInviteDto) {
        val invite = tribeInviteRepository.findByToken(token)
        if (invite == null || !invite.isValid()) {
            throw InviteNotFoundException()
        }

        if (!encryptionService.matches(dto.password, invite.passwordHash)) {
            throw InvalidPasswordException()
        }

        val userId = PassportContent.fromStaticSecurityContext().userId
        val tribeResponse = tribeServiceRequests.addTribeCoach(invite, userId)

        // Candidate for optimization (:
        for (id in tribeResponse.groupIds) {
            groupServiceRequests.joinGroup(invite, id)
        }
    }
}