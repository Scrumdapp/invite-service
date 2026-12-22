package com.scrumdapp.inviteservice.requestclient.tribes

interface TribeServiceRequests {
    fun getTribes(): List<TribeOverviewResponse>
    fun getTribeGroups(tribeId: Long): List<Long>
}