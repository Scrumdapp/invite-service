package com.scrumdapp.inviteservice.security.authorization

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class HasTribeAccess (
    val paramName: String = "",
)