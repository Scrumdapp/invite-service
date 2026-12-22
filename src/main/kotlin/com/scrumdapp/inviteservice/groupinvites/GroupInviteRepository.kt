package com.scrumdapp.inviteservice.groupinvites

import org.springframework.data.jpa.repository.JpaRepository

interface GroupInviteRepository : JpaRepository<GroupInvite, Long> {
    fun findByTokenAndGroupId(token: String, groupId: Long): GroupInvite?
    fun findAllByGroupId(groupId: Long): List<GroupInvite>
}