package com.scrumdapp.inviteservice.tribeinvites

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
@Table(name = "tribe_invites")
class TribeInvite(
    var tribeId: Long,
    override var passwordHash: String,
    override var expiresAt: LocalDateTime = LocalDateTime.now().plusDays(1)
) : Invite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    override var id: Long = 0

    @Column(nullable = false, unique = true)
    override var token: String = UUID.randomUUID().toString()

    @Column(nullable = false)
    override var isActive: Boolean = true

    @Column(nullable = false)
    override var createdAt: LocalDateTime = LocalDateTime.now()
}