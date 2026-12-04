package com.scrumdapp.inviteservice.requestclient.tribes

data class TribeServiceInviteResponse(
    val id: Long,
    val name: String,
    val backgroundPreference: String?,
    val groupCount: Int,
    val groupIds: List<Long>,
    val isActive: Boolean,
)