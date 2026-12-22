package com.scrumdapp.inviteservice.tribeinvites

import com.scrumdapp.inviteservice.tribeinvites.dto.TribeInviteResponse
import java.time.format.DateTimeFormatter

fun TribeInvite.toInviteResponse(): TribeInviteResponse {
    return TribeInviteResponse(
        this.id,
        this.tribeId,
        this.token,
        "${expiresAt.format(DateTimeFormatter.ISO_DATE_TIME)}Z",
        this.isActive
    )
}
