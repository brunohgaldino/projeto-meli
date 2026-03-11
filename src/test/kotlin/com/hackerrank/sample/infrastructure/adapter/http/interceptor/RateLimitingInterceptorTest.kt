package com.hackerrank.sample.infrastructure.adapter.http.interceptor

import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.kotlin.*
import java.io.PrintWriter
import java.io.StringWriter

class RateLimitingInterceptorTest {

    private val interceptor = RateLimitingInterceptor()

    private val request: HttpServletRequest = mock()
    private val response: HttpServletResponse = mock()

    private lateinit var sw: StringWriter
    private lateinit var pw: PrintWriter

    @BeforeEach
    fun setUp() {
        whenever(request.getHeader(any())).thenReturn(null)
        whenever(request.remoteAddr).thenReturn("127.0.0.1")

        // prepare writer and stub it before any preHandle invocation to avoid NPE
        sw = StringWriter()
        pw = PrintWriter(sw)
        whenever(response.writer).thenReturn(pw)

        // mock void methods to be no-ops
        doNothing().whenever(response).setStatus(any())
        doNothing().whenever(response).setHeader(any(), any())
    }

    @Test
    fun `preHandle should allow when under rate limit`() {
        val result = interceptor.preHandle(request, response, Any())

        assertTrue(result)
        // verify that setStatus was never called with TOO_MANY_REQUESTS
        verify(response, never()).setStatus(eq(429))
    }

    @Test
    fun `preHandle should block when rate limit exceeded`() {
        // consume tokens by calling preHandle RATE_LIMIT_COUNT times + 1
        repeat(101) {
            interceptor.preHandle(request, response, Any())
        }

        val allowed = interceptor.preHandle(request, response, Any())

        assertFalse(allowed)
        verify(response, atLeastOnce()).setStatus(eq(429))
        val body = sw.toString()
        assertTrue(body.contains("Rate limit exceeded"))
    }
}
