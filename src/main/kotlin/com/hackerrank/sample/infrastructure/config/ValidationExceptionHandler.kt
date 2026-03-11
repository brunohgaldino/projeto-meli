package com.hackerrank.sample.infrastructure.config

import com.hackerrank.sample.infrastructure.adapter.http.response.ErrorResponse
import com.hackerrank.sample.infrastructure.adapter.http.response.ValidationDetail
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.ProblemDetail
import org.springframework.web.ErrorResponse as SpringErrorResponse
import org.springframework.web.ErrorResponseException
import org.springframework.web.context.request.WebRequest
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.net.URI

/**
 * Handler customizado para problemas de validação do Spring 6+
 * Transforma ProblemDetail em ErrorResponse com detalhes de validação
 */
@RestControllerAdvice
class ValidationExceptionHandler {

    @ExceptionHandler(ErrorResponseException::class)
    fun handleErrorResponseException(
        ex: ErrorResponseException,
        request: WebRequest
    ): ResponseEntity<ErrorResponse> {
        val problemDetail = ex.body

        // Extrair mensagem de validação do detalhe do problema
        val message = problemDetail.detail ?: "Validation error"
        val details = mutableListOf<ValidationDetail>()

        // Se houver mais informações no problemDetail, extrair delas
        if (problemDetail.properties != null) {
            val props = problemDetail.properties
            props.forEach { (key, value) ->
                details.add(
                    ValidationDetail(
                        field = key.toString(),
                        message = value.toString()
                    )
                )
            }
        }

        val errorResponse = ErrorResponse(
            status = problemDetail.status ?: HttpStatus.BAD_REQUEST.value(),
            error = HttpStatus.BAD_REQUEST.reasonPhrase ?: "Bad Request",
            message = message,
            errorType = "VALIDATION_ERROR",
            path = request.getDescription(false).replace("uri=", ""),
            details = if (details.isNotEmpty()) details else null
        )

        return ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST)
    }
}

