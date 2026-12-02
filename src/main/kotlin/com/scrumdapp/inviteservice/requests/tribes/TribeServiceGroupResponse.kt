package com.scrumdapp.inviteservice.requests.tribes

data class TribeServiceGroupResponse(
    val id: Long,
    val name: String,
    val userCount: Int,
)