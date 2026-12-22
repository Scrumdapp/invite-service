package com.scrumdapp.inviteservice.tribeinvites

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TribeInviteRepository: JpaRepository<TribeInvite, Long> {

    fun findAllByTribeId(tribeId: Long): List<TribeInvite>

    fun findByTokenAndTribeId(token: String, tribeId: Long): TribeInvite?
}