package com.scrumdapp.inviteservice.tribeinvites

data class TribeInviteSagaData(
    val userId: Long,
    val tribeId: Long,
    val groupIds: List<Long>,
)