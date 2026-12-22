package com.scrumdapp.inviteservice.exceptions

import com.scrumdapp.pkgs.errorhandling.mvc.exceptions.ApplicationException
import org.slf4j.event.Level
import org.springframework.http.HttpStatus

class InviteNotFoundException(
    cause: Throwable? = null,
    logLevel: Level = Level.DEBUG
): ApplicationException(
    HttpStatus.NOT_FOUND,
    "INVITE_NOT_FOUND",
    "errors.invite.notFound.title",
    "errors.invite.notFound.description",
    logLevel,
    cause,
)