package com.scrumdapp.inviteservice.requestclient.groups

data class GroupResponse (
    val id: Long,
    val name: String?,
    val backgroundPreference: String?,
    val isActive: Boolean,
    val feature: List<Long>,
    val groupOwner: Long
)