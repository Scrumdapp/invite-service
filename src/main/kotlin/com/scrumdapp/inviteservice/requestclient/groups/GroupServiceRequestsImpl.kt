package com.scrumdapp.inviteservice.requestclient.groups

import com.scrumdapp.inviteservice.common.Invite
import com.scrumdapp.inviteservice.safetycodes.SafetyCodeService
import com.scrumdapp.inviteservice.requestclient.DownstreamRequestClient
import com.scrumdapp.passportplugin.jwt.PassportContent
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpMethod
import org.springframework.stereotype.Component

@Component
class GroupServiceRequestsImpl(
    @Value($$"${services.group-service}") private val groupServiceUrl: String,
    private val client: DownstreamRequestClient,
    private val safetyCodeService: SafetyCodeService
): GroupServiceRequests {

    override fun joinGroup(invite: Invite, groupId: Long): GroupResponse {
        val userId = PassportContent.fromStaticSecurityContext().userId
        val code = safetyCodeService.createCode(invite)
        val uri = "$groupServiceUrl/groups/$groupId/users?token=$code"
        val body = mapOf("user_id" to userId)

        return client.performRequest(HttpMethod.POST, uri, body)
    }
}