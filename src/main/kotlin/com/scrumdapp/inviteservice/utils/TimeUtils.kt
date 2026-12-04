package com.scrumdapp.inviteservice.utils

import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId


fun localDateTimeOfString(input: String): LocalDateTime {
    val parsedInstant = Instant.parse(input)
    return LocalDateTime.ofInstant(parsedInstant, ZoneId.of("UTC"))
}