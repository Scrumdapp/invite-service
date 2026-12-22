package com.scrumdapp.inviteservice.security

import com.scrumdapp.inviteservice.security.authorization.TribeAccessInterceptor
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.InterceptorRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

@Configuration
class MvcConfig(
    private val tribeAccessInterceptor: TribeAccessInterceptor,
): WebMvcConfigurer {

    override fun addInterceptors(registry: InterceptorRegistry) {
        registry.addInterceptor(tribeAccessInterceptor)
    }
}