package com.scrumdapp.inviteservice.exceptions

import com.scrumdapp.pkgs.errorhandling.mvc.exceptions.ApplicationException
import org.slf4j.event.Level
import org.springframework.http.HttpStatus

class InvalidPasswordException(
    cause: Throwable? = null,
    logLevel: Level = Level.DEBUG,
): ApplicationException(
    HttpStatus.UNAUTHORIZED,
    "INCORRECT_PASSWORD",
    "errors.invite.unauthorized.title",
    "errors.invite.unauthorized.description",
    logLevel,
    cause,
)