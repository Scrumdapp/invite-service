package com.scrumdapp.inviteservice.requests.tribes

import com.scrumdapp.inviteservice.groupinvites.GroupInvite
import com.scrumdapp.inviteservice.requests.DownstreamRequestClient
import com.scrumdapp.inviteservice.safetycodes.SafetyCodeService
import com.scrumdapp.inviteservice.tribeinvites.TribeInvite
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpMethod
import org.springframework.stereotype.Service

@Service
class TribeServiceRequestsImpl(
    @Value($$"${services.tribe-service}") private val tribeServiceUrl: String,
    private val client: DownstreamRequestClient,
    private val safetyCodeService: SafetyCodeService
): TribeServiceRequests {

    override fun getUserTribes(): List<TribeOverviewResponse> {
        return client.performRequest(HttpMethod.GET, "$tribeServiceUrl/tribes")
    }

    override fun getTribeGroups(tribeId: Long): List<TribeServiceGroupResponse> {
        return client.performRequest(HttpMethod.GET, "$tribeServiceUrl/tribes/$tribeId/groups")
    }

    override fun addTribeCoach(invite: TribeInvite, userId: Long): TribeServiceInviteResponse {
        val safetyCode = safetyCodeService.createCode(invite)
        return client.performRequest(HttpMethod.POST, "$tribeServiceUrl/tribes/${invite.tribeId}/coach?token=$safetyCode")
    }
}