package com.scrumdapp.inviteservice.groupinvites

import com.scrumdapp.inviteservice.common.AcceptInviteDto
import com.scrumdapp.inviteservice.common.CreateInviteDto
import com.scrumdapp.inviteservice.groupinvites.dto.GroupInviteResponse
import com.scrumdapp.passportplugin.annotations.groupAccess.IsInGroup
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/invites/groups")
class InviteController(
    private val inviteService: GroupInviteService
) {
    @GetMapping("/{groupId}")
    @IsInGroup
    fun getAllByGroup(
        @PathVariable groupId: Long,
    ): List<GroupInviteResponse> {
        return inviteService.getGroupInvites(groupId)
    }

    @PostMapping("/{groupId}")
    @IsInGroup
    fun createGroupInvite(
        @PathVariable groupId: Long,
        @RequestBody @Valid dto: CreateInviteDto
    ): GroupInviteResponse {
        return inviteService.createGroupInvite(groupId, dto)
    }

    // Maybe only the token here? This would mean we could generalize the endpoint for both groups & tribes
    @GetMapping("/{groupId}/accept/{token}")
    fun getById(
        @PathVariable groupId: Long,
        @PathVariable token: String,
    ): GroupInviteResponse{
        return inviteService.getGroupInviteByToken(token, groupId)
    }

    @PostMapping("/{groupId}/accept")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun accept(
        @PathVariable groupId: Long,
        @RequestBody @Valid dto: AcceptInviteDto,
    ) {
        inviteService.acceptGroupInvite(dto, groupId)
    }

    @DeleteMapping("/{groupId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(
        @PathVariable groupId: Long,
        @RequestParam(required = true) inviteId: Long,
    ) {
        inviteService.deleteGroupInvite(inviteId)
    }
}