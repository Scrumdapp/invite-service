package com.scrumdapp.inviteservice.safetycodes

import com.scrumdapp.inviteservice.common.Invite
import com.scrumdapp.inviteservice.groupinvites.GroupInvite
import com.scrumdapp.inviteservice.tribeinvites.TribeInvite
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDateTime

@Table(name = "invite_safety_codes")
@Entity
class SafetyCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0

    @Column(nullable = false)
    var code: String = ""

    @ManyToOne
    @JoinColumn(name = "group_invite_id", nullable = true)
    var groupInvite: GroupInvite? = null

    @ManyToOne
    @JoinColumn(name = "tribe_invite_id", nullable = true)
    var tribeInvite: TribeInvite? = null

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now()

    constructor(code: String, invite: Invite) {
        this.code = code
        when (invite) {
            is GroupInvite -> this.groupInvite = invite
            is TribeInvite -> this.tribeInvite = invite
            else -> throw IllegalArgumentException("Unsupported invite type: ${invite::class}")
        }
    }
}