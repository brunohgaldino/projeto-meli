package com.hackerrank.sample.infrastructure.adapter.http.response

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class ErrorResponse(
    val timestamp: String = LocalDateTime.now().toString(),
    val status: Int,
    val error: String,
    val message: String,
    @JsonProperty("error_type")
    val errorType: String,
    val path: String? = null,
    val details: List<ValidationDetail>? = null
)

data class ValidationDetail(
    val field: String,
    val rejectedValue: Any? = null,
    val message: String
)

