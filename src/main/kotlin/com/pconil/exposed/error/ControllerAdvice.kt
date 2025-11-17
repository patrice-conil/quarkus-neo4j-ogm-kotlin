package com.pconil.exposed.error

import jakarta.ws.rs.core.Response
import jakarta.ws.rs.ext.Provider
import org.jboss.resteasy.reactive.RestResponse
import org.jboss.resteasy.reactive.server.ServerExceptionMapper

@Provider
class ControllerAdvice {
    @Suppress("unused")
    @ServerExceptionMapper
    fun noSuchElementException(e: NoSuchElementException): Response =
        RestResponse<String>.status(
            Response.Status.NOT_FOUND,
            ErrorInfo(e.message.orEmpty(), Response.Status.NOT_FOUND.statusCode))
            .toResponse()
}
