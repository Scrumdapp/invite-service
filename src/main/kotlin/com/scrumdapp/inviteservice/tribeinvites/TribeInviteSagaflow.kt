package com.scrumdapp.inviteservice.tribeinvites

import com.scrumdapp.pkgs.kafka.saga.messages.groups.AddUserToGroupsSagaEventV1
import com.scrumdapp.pkgs.kafka.saga.messages.passport.InvalidatePassportSagaEventV1
import com.scrumdapp.pkgs.kafka.saga.messages.tribes.AddUserToTribeSagaEventV1
import com.scrumdapp.pkgs.kafka.saga.orchestrator.SagaOrchestrator
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class TribeInviteSagaflow: SagaOrchestrator<TribeInviteSagaData>(TribeInviteSagaData::class.java, {
    val logger = LoggerFactory.getLogger(javaClass)

    receivingTopic("com.scrumdapp.saga.invites.accept_tribe_invite_orchestrator")

    step {
        createEventBody(AddUserToTribeSagaEventV1::class.java) { _, data ->
            AddUserToTribeSagaEventV1(
                data.userId,
                data.tribeId
            )
        }
        failed { model, data -> logger.info("Accept tribe invite flow failed for user {} when joining tribe {}: {}", data.userId, data.tribeId, model) }
    }

    step {
        createEventBody(AddUserToGroupsSagaEventV1::class.java) { _, data ->
            AddUserToGroupsSagaEventV1(
                data.userId,
                data.groupIds,
                true
            )
        }
        failed { model, data -> logger.info("Accept tribe invite flow failed for user {} when joining groups {}: {}", data.userId, data.groupIds, model) }
    }

    step {
        createEventBody(InvalidatePassportSagaEventV1::class.java) {_, data ->
            InvalidatePassportSagaEventV1(data.userId)
        }
        failed { model, data -> logger.info("Failed to invalidate passport for user {}: {}", data.userId, model) }
    }
})


