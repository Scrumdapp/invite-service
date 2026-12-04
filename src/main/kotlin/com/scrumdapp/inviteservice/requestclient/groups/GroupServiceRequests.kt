package com.scrumdapp.inviteservice.requestclient.groups

import com.scrumdapp.inviteservice.common.Invite

interface GroupServiceRequests {

    fun joinGroup(invite: Invite, groupId: Long): GroupResponse
}