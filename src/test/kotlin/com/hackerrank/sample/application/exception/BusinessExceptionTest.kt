package com.hackerrank.sample.application.exception

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class BusinessExceptionTest {

    @Test
    fun `should use default message when no arguments`() {
        val ex = BusinessException()
        assertEquals("Business rule violation", ex.message)
        assertNull(ex.cause)
    }

    @Test
    fun `should set custom message`() {
        val ex = BusinessException("Custom business error")
        assertEquals("Custom business error", ex.message)
    }

    @Test
    fun `should set cause`() {
        val cause = IllegalArgumentException("Invalid arg")
        val ex = BusinessException("With cause", cause)
        assertEquals("With cause", ex.message)
        assertEquals(cause, ex.cause)
    }

    @Test
    fun `should extend ApplicationException`() {
        val ex = BusinessException()
        assertTrue(ex is ApplicationException)
    }
}