package com.scrumdapp.inviteservice.requests.groups

import com.scrumdapp.inviteservice.common.Invite

interface GroupServiceRequests {

    fun joinGroup(invite: Invite, groupId: Long): GroupResponse
}