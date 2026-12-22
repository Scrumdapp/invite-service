package com.scrumdapp.inviteservice.groupinvites.dto

data class GroupInviteResponse(
    val id: Long,
    val groupId: Long,
    val token: String,
    val expiresAt: String,
    val isActive: Boolean
)
