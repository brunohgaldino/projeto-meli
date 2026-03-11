package com.hackerrank.sample.infrastructure.adapter.http.handler

import com.hackerrank.sample.application.exception.ApplicationException
import com.hackerrank.sample.domain.exception.ProductNotFoundException
import com.hackerrank.sample.domain.exception.DomainException
import com.hackerrank.sample.infrastructure.adapter.http.response.ErrorResponse
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.mock.web.MockHttpServletRequest
import org.springframework.web.context.request.ServletWebRequest

class GlobalExceptionHandlerTest {

    private val handler = GlobalExceptionHandler()

    @Test
    fun `handle ProductNotFoundException returns not found response`() {
        val ex = ProductNotFoundException(123)
        val request = ServletWebRequest(MockHttpServletRequest("GET", "/api/v1/products/compare"))

        val response = handler.handleProductNotFoundException(ex, request)

        assertEquals(404, response.body?.status)
        assertEquals("PRODUCT_NOT_FOUND", response.body?.errorType)
    }

    @Test
    fun `handle DomainException returns bad request`() {
        val ex = DomainException("domain error")
        val request = ServletWebRequest(MockHttpServletRequest("GET", "/api/test"))

        val response = handler.handleDomainException(ex, request)

        assertEquals(400, response.body?.status)
        assertEquals("DOMAIN_ERROR", response.body?.errorType)
    }

    @Test
    fun `handle ApplicationException returns internal server error`() {
        val ex = ApplicationException("app error")
        val request = ServletWebRequest(MockHttpServletRequest("GET", "/api/test"))

        val response = handler.handleApplicationException(ex, request)

        assertEquals(500, response.body?.status)
        assertEquals("APPLICATION_ERROR", response.body?.errorType)
    }

    @Test
    fun `handle IllegalArgumentException returns bad request`() {
        val ex = IllegalArgumentException("invalid")
        val request = ServletWebRequest(MockHttpServletRequest("GET", "/api/test"))

        val response = handler.handleIllegalArgumentException(ex, request)

        assertEquals(400, response.body?.status)
        assertEquals("INVALID_ARGUMENT", response.body?.errorType)
    }
}

