package com.scrumdapp.inviteservice.requestclient.tribes

import com.scrumdapp.inviteservice.tribeinvites.TribeInvite
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Primary
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Service
import kotlin.math.log

@Service
@Primary
@Profile("use-mock-service")
class TribeServiceRequestsMock(): TribeServiceRequests {

    private val logger = LoggerFactory.getLogger(javaClass)

    init {
        logger.info("Using mock service to emulate tribe service requests")
    }

    override fun getTribes(): List<TribeOverviewResponse> {
        logger.info("Sending requests to get tribes for current user")
        return listOf(
            TribeOverviewResponse(1, "inner space", null, 4, true),
            TribeOverviewResponse(2, "outer space", "4_5", 1, true),
            TribeOverviewResponse(6, "centered in space", null, 8, false),
        )
    }

    override fun addTribeCoach(
        invite: TribeInvite,
        userId: Long
    ): TribeServiceInviteResponse {
        logger.info("Sending request to join tribe ${invite.tribeId}, with tribe ${invite.tribeId}")
        return TribeServiceInviteResponse(
            invite.tribeId,
            "Last space",
            null,
            3,
            listOf(1, 42, 69),
            true
        )
    }

}