package com.scrumdapp.inviteservice.groupinvites

import com.scrumdapp.pkgs.kafka.saga.messages.groups.AddUserToGroupsSagaEventV1
import com.scrumdapp.pkgs.kafka.saga.messages.passport.InvalidatePassportSagaEventV1
import com.scrumdapp.pkgs.kafka.saga.orchestrator.SagaOrchestrator
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class GroupInviteSagaflow: SagaOrchestrator<GroupInviteSagaData>(GroupInviteSagaData::class.java, {
    val logger: Logger = LoggerFactory.getLogger(javaClass)

    receivingTopic("com.scrumdapp.saga.invites.accept_group_invite_orchestrator")

    step {
        createEventBody(AddUserToGroupsSagaEventV1::class.java) { _, data ->
            AddUserToGroupsSagaEventV1(
                data.userId,
                listOf(data.groupId),
                false
            )
        }
        failed { model, data -> logger.info("Accept group invite flow failed for user {} when joining group {}: {}", data.userId, data.groupId, model) }
    }

    step {
        createEventBody(InvalidatePassportSagaEventV1::class.java) { _, data ->
            InvalidatePassportSagaEventV1(data.userId)
        }
        failed { model, data -> logger.info("Failed to invalidate passport for user {}: {}", data.userId, model) }
    }
})