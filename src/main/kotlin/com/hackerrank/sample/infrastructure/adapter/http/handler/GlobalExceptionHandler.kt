package com.hackerrank.sample.infrastructure.adapter.http.handler

import com.hackerrank.sample.application.exception.ApplicationException
import com.hackerrank.sample.domain.exception.DomainException
import com.hackerrank.sample.domain.exception.ProductNotFoundException
import com.hackerrank.sample.infrastructure.adapter.http.response.ErrorResponse
import com.hackerrank.sample.infrastructure.adapter.http.response.ValidationDetail
import jakarta.validation.ConstraintViolationException
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.context.request.WebRequest
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler

/**
 * Handler global para exceções da API
 * Centraliza o tratamento de exceções e retorna respostas de erro consistentes
 */
@RestControllerAdvice
class GlobalExceptionHandler : ResponseEntityExceptionHandler() {

    private val logger = LoggerFactory.getLogger(javaClass)

    /**
     * Trata ProductNotFoundException - Erro 404
     */
    @ExceptionHandler(ProductNotFoundException::class)
    fun handleProductNotFoundException(
        ex: ProductNotFoundException,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        logger.warn("Product not found exception", ex)

        val errorResponse = ErrorResponse(
            status = HttpStatus.NOT_FOUND.value(),
            error = HttpStatus.NOT_FOUND.reasonPhrase ?: "Not Found",
            message = ex.message ?: "Product not found",
            errorType = "PRODUCT_NOT_FOUND",
            path = request.getDescription(false).replace("uri=", "")
        )
        return ResponseEntity(errorResponse, HttpStatus.NOT_FOUND)
    }

    /**
     * Trata exceções de domínio
     */
    @ExceptionHandler(DomainException::class)
    fun handleDomainException(
        ex: DomainException,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        logger.warn("Domain exception occurred", ex)

        val errorResponse = ErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = HttpStatus.BAD_REQUEST.reasonPhrase ?: "Bad Request",
            message = ex.message ?: "Domain error occurred",
            errorType = "DOMAIN_ERROR",
            path = request.getDescription(false).replace("uri=", "")
        )
        return ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST)
    }

    /**
     * Trata exceções de aplicação
     */
    @ExceptionHandler(ApplicationException::class)
    fun handleApplicationException(
        ex: ApplicationException,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        logger.error("Application exception occurred", ex)

        val errorResponse = ErrorResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
            error = HttpStatus.INTERNAL_SERVER_ERROR.reasonPhrase ?: "Internal Server Error",
            message = ex.message ?: "Application error occurred",
            errorType = "APPLICATION_ERROR",
            path = request.getDescription(false).replace("uri=", "")
        )
        return ResponseEntity(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR)
    }

    /**
     * Trata IllegalArgumentException
     */
    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgumentException(
        ex: IllegalArgumentException,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        logger.warn("Illegal argument exception", ex)

        val errorResponse = ErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = HttpStatus.BAD_REQUEST.reasonPhrase ?: "Bad Request",
            message = ex.message ?: "Invalid argument",
            errorType = "INVALID_ARGUMENT",
            path = request.getDescription(false).replace("uri=", "")
        )
        return ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST)
    }

    /**
     * Trata ConstraintViolationException - Validação de parâmetros com @Positive, etc
     */
    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolationException(
        ex: ConstraintViolationException,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        logger.warn("Constraint violation exception", ex)

        val details = ex.constraintViolations.map { violation ->
            ValidationDetail(
                field = violation.propertyPath.toString(),
                rejectedValue = violation.invalidValue,
                message = violation.message
            )
        }

        val errorResponse = ErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = HttpStatus.BAD_REQUEST.reasonPhrase ?: "Bad Request",
            message = "Validation failed: ${details.joinToString(", ") { it.message }}",
            errorType = "VALIDATION_ERROR",
            path = request.getDescription(false).replace("uri=", ""),
            details = details
        )
        return ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST)
    }

    /**
     * Trata MethodArgumentTypeMismatchException - Tipo inválido para parâmetro
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException::class)
    fun handleMethodArgumentTypeMismatch(
        ex: MethodArgumentTypeMismatchException,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        logger.warn("Method argument type mismatch", ex)

        val detail = ValidationDetail(
            field = ex.name,
            rejectedValue = ex.value,
            message = "Invalid value for parameter '${ex.name}': expected ${ex.requiredType?.simpleName} but got '${ex.value}'"
        )

        val errorResponse = ErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = HttpStatus.BAD_REQUEST.reasonPhrase ?: "Bad Request",
            message = "Invalid parameter type: ${ex.message}",
            errorType = "INVALID_PARAMETER_TYPE",
            path = request.getDescription(false).replace("uri=", ""),
            details = listOf(detail)
        )
        return ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST)
    }

    /**
     * Trata exceções genéricas não capturadas por outros handlers
     */
    @ExceptionHandler(Exception::class)
    fun handleGlobalException(
        ex: Exception,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        logger.error("Unexpected exception occurred", ex)

        val errorResponse = ErrorResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
            error = HttpStatus.INTERNAL_SERVER_ERROR.reasonPhrase ?: "Internal Server Error",
            message = ex.message ?: "An unexpected error occurred",
            errorType = "INTERNAL_ERROR",
            path = request.getDescription(false).replace("uri=", "")
        )
        return ResponseEntity(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}

