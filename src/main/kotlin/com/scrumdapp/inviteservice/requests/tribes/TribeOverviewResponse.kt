package com.scrumdapp.inviteservice.requests.tribes

data class TribeOverviewResponse(
    val id: Long,
    val name: String,
    val backgroundPreference: String?,
    val groupCount: Int,
    val isActive: Boolean,
)