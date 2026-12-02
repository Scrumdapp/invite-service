package com.scrumdapp.inviteservice.requests.tribes

data class TribeServiceInviteResponse(
    val id: Long,
    val name: String,
    val backgroundPreference: String?,
    val groupCount: Int,
    val groupIds: List<Long>,
    val isActive: Boolean,
)