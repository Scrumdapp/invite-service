package com.scrumdapp.inviteservice.security.authorization

import com.scrumdapp.errorhandling.security.exceptions.ForbiddenException
import com.scrumdapp.inviteservice.requestclient.tribes.TribeServiceRequests
import com.scrumdapp.passportplugin.jwt.PassportContent
import com.scrumdapp.passportplugin.utils.getTemplateVariables
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Component
import org.springframework.web.method.HandlerMethod
import org.springframework.web.servlet.HandlerInterceptor

@Component
class TribeAccessInterceptor(
    private val tribeRequestClient: TribeServiceRequests
): HandlerInterceptor {

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        if ( handler !is HandlerMethod) return true

        val anno = handler.getMethodAnnotation(HasTribeAccess::class.java) ?: return true
        val pathVariables = request.getTemplateVariables()
        val tribeId = pathVariables[anno.paramName.ifEmpty { "tribeId" }]?.toLongOrNull()
            ?: throw IllegalStateException("Could not find requested param name in request")

        val tribes = tribeRequestClient.getTribes()

        if (tribes.find { it.id == tribeId } == null) throw ForbiddenException()
        return true
    }
}