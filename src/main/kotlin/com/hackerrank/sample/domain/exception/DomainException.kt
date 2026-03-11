package com.hackerrank.sample.domain.exception

/**
 * Exceção base para erros de domínio
 */
open class DomainException(
    message: String = "Domain exception occurred",
    cause: Throwable? = null
) : RuntimeException(message, cause)

