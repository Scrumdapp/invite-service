package com.scrumdapp.inviteservice.groupinvites

import org.springframework.data.jpa.repository.JpaRepository

interface GroupInviteRepository : JpaRepository<GroupInvite, Long> {
    fun findByToken(token: String): GroupInvite?
    fun findAllByGroupId(groupId: Long): List<GroupInvite>
}