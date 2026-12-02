package com.scrumdapp.inviteservice.tribeinvites

import com.scrumdapp.inviteservice.common.AcceptInviteDto
import com.scrumdapp.inviteservice.common.CreateInviteDto
import com.scrumdapp.inviteservice.tribeinvites.dto.TribeInviteResponse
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
@RequestMapping("/invites/tribes")
class TribeInviteController(
    private val tribeInviteService: TribeInviteService
) {
    @GetMapping("/{tribeId}")
    fun getTribeInvites(
        @PathVariable("tribeId") tribeId: Long,
    ): List<TribeInviteResponse> {
        return tribeInviteService.getTribeInvites(tribeId)
    }

    @PostMapping("/{tribeId}")
    fun createTribeInvite(
        @PathVariable("tribeId") tribeId: Long,
        @Valid @RequestBody dto: CreateInviteDto
    ): TribeInviteResponse {
        return tribeInviteService.createTribeInvite(tribeId, dto)
    }

    @DeleteMapping("/{tribeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteTribeInvite(
        @RequestParam("inviteId", required = true) inviteId: Long
    ) {
        return tribeInviteService.deleteTribeInvite(inviteId)
    }

    @GetMapping("/accept/{token}")
    fun getTribeInvite(
        @PathVariable("token") token: String
    ): TribeInviteResponse {
        return tribeInviteService.getTribeInvite(token)
    }

    @PostMapping("/accept/{token}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun acceptTribeInvite(
        @PathVariable("token") token: String,
        @Valid @RequestBody dto: AcceptInviteDto
    ) {
        tribeInviteService.acceptTribeInvite(token, dto)
    }
}