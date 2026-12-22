package com.scrumdapp.inviteservice.requestclient.tribes

data class TribeOverviewResponse(
    val id: Long,
    val name: String,
    val backgroundPreference: String?,
    val groupCount: Int,
    val isActive: Boolean,
)