package com.scrumdapp.inviteservice.requests.tribes

import com.scrumdapp.inviteservice.tribeinvites.TribeInvite

interface TribeServiceRequests {

    fun getUserTribes(): List<TribeOverviewResponse>

    fun getTribeGroups(tribeId: Long): List<TribeServiceGroupResponse>

    fun addTribeCoach(invite: TribeInvite, userId: Long): TribeServiceInviteResponse
}