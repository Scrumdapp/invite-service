package com.scrumdapp.inviteservice.tribeinvites.dto

data class TribeInviteResponse(
    val id: Long,
    val tribeId: Long,
    val token: String,
    val expiresAt: String,
    val isActive: Boolean,
)