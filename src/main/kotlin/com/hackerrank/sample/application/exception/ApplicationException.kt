package com.hackerrank.sample.application.exception

/**
 * Exceção base para erros de aplicação
 */
open class ApplicationException(
    message: String = "Application error occurred",
    cause: Throwable? = null
) : RuntimeException(message, cause)

