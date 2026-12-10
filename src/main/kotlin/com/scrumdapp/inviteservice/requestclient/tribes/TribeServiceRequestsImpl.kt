package com.scrumdapp.inviteservice.requestclient.tribes

import com.scrumdapp.inviteservice.requestclient.DownstreamRequestClient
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

    override fun getTribes(): List<TribeOverviewResponse> {
        return client.performRequest(HttpMethod.GET, "$tribeServiceUrl/tribes")
    }

    override fun getTribeGroups(tribeId: Long): List<Long> {
        return client.performRequest(HttpMethod.GET, "$tribeServiceUrl/interal/tribes/$tribeId/groups")
    }
}