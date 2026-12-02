package com.scrumdapp.inviteservice.security

import com.scrumdapp.errorhandling.security.CustomAccessDeniedHandler
import com.scrumdapp.errorhandling.security.CustomAuthenticationEntrypoint
import com.scrumdapp.errorhandling.security.useExceptionHandling
import com.scrumdapp.passportplugin.filters.PassportAuthFilter
import com.scrumdapp.passportplugin.filters.usePassport
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
class SecurityConfig(
    private val passportAuthFilter: PassportAuthFilter,
    private val authEntryPointHandler: CustomAuthenticationEntrypoint,
    private val accessDeniedHandler: CustomAccessDeniedHandler
) {

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .usePassport(passportAuthFilter)
            .useExceptionHandling(authEntryPointHandler, accessDeniedHandler)
            .authorizeHttpRequests { auth ->
                auth
                    .requestMatchers("/invites/groups/{groupId}").hasAuthority("COACH")
                    .requestMatchers("/invites/groups/accept/**").hasAnyAuthority("STUDENT", "COACH")
                    .requestMatchers("/invites/tribes/{inviteId}").hasAuthority("COACH")
                    .requestMatchers("/invites/tribes/accept/**").hasAnyAuthority("STUDENT", "COACH")
                    .requestMatchers("/invites/safety").hasAnyAuthority("STUDENT", "COACH")
            }
        return http.build()
    }
}