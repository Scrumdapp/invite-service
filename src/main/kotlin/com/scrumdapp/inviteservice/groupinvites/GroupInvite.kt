package com.scrumdapp.inviteservice.groupinvites

import com.scrumdapp.inviteservice.common.Invite
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "group_invites")
class GroupInvite : Invite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    override var id: Long = 0

    @Column(name = "group_id", nullable = false)
    var groupId: Long = 0

    @Column(nullable = false, unique = true)
    override var token: String = UUID.randomUUID().toString()

    @Column(name = "password_hash", nullable = false)
    override var passwordHash: String = ""

    @Column(name = "created_at", nullable = false)
    override var createdAt: LocalDateTime = LocalDateTime.now()

    @Column(name = "expires_at", nullable = false)
    override var expiresAt: LocalDateTime = LocalDateTime.now().plusDays(1)

    @Column(name = "is_active", nullable = false)
    override var isActive: Boolean = true
}