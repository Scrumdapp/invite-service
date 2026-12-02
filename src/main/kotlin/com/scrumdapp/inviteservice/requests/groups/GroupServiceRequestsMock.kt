package com.scrumdapp.inviteservice.requests.groups

import com.scrumdapp.inviteservice.common.Invite
import com.scrumdapp.inviteservice.safetycodes.SafetyCodeService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Primary
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Service

@Service
@Primary
@Profile("use-mock-service")
class GroupServiceRequestsMock(
    private val logger: Logger = LoggerFactory.getLogger(GroupServiceRequestsMock::class.java),
    private val safetyCodeService: SafetyCodeService
): GroupServiceRequests {

    init {
        logger.info("Using mock service to emulate group service requests")
    }

    override fun joinGroup(invite: Invite, groupId: Long): GroupResponse {
        return GroupResponse(
            groupId,
            "Inner space",
            "4_5",
            true,
            emptyList(),
            1
        )
    }
}