package com.scrumdapp.inviteservice.requestclient.tribes

import com.scrumdapp.inviteservice.tribeinvites.TribeInvite

interface TribeServiceRequests {

    fun getTribes(): List<TribeOverviewResponse>

    fun addTribeCoach(invite: TribeInvite, userId: Long): TribeServiceInviteResponse
}