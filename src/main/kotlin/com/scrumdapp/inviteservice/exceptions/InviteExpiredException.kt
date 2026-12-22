package com.scrumdapp.inviteservice.exceptions

import com.scrumdapp.pkgs.errorhandling.mvc.exceptions.ApplicationException
import org.slf4j.event.Level
import org.springframework.http.HttpStatus

class InviteExpiredException(
cause: Throwable? = null,
logLevel: Level = Level.DEBUG
): ApplicationException(
    HttpStatus.BAD_REQUEST,
    "INVITE_EXPIRED",
    "errors.invite.expired.title",
    "errors.invite.expired.description",
    logLevel,
    cause,
)