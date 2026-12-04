package com.scrumdapp.inviteservice.common

import java.time.LocalDateTime

interface Invite {
    val id: Long
    val token: String
    val passwordHash: String
    val createdAt: LocalDateTime
    val expiresAt: LocalDateTime
    val isActive: Boolean

    fun isValid(): Boolean {
        if (!this.isActive) return false
        if (this.expiresAt.isBefore(LocalDateTime.now())) return false
        return true
    }
}
