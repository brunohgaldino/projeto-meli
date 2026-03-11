package com.hackerrank.sample.application.exception

/**
 ** Exceção de aplicação para erros de negócio
 */
class BusinessException(
    message: String = "Business rule violation",
    cause: Throwable? = null
) : ApplicationException(message, cause)

