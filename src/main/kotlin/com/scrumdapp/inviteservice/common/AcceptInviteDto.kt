package com.scrumdapp.inviteservice.common

import org.hibernate.validator.constraints.UUID

data class AcceptInviteDto(
    val password: String,
    @field:UUID(message = "errors.validation.token.invalid")
    val token: String
)