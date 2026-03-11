package com.hackerrank.sample.infrastructure.adapter.http.interceptor

import io.github.bucket4j.Bandwidth
import io.github.bucket4j.Bucket
import io.github.bucket4j.Bucket4j
import io.github.bucket4j.Refill
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Component
import org.springframework.web.servlet.HandlerInterceptor
import java.time.Duration
import java.util.concurrent.ConcurrentHashMap

/**
 * Interceptor para Rate Limiting e Timeout
 * Protege a API contra abuso e requisições lentas
 */
@Component
class RateLimitingInterceptor : HandlerInterceptor {

    private val logger = LoggerFactory.getLogger(javaClass)
    private val buckets = ConcurrentHashMap<String, Bucket>()

    /**
     * Limite: 100 requisições por minuto por IP
     * Timeout: 30 segundos por requisição
     */
    override fun preHandle(
        request: HttpServletRequest,
        response: HttpServletResponse,
        handler: Any
    ): Boolean {
        val clientIp = getClientIp(request)
        val startTime = System.currentTimeMillis()

        // 1. Validar Rate Limiting
        if (!checkRateLimit(clientIp, response)) {
            logger.warn("Rate limit exceeded for IP: {}", clientIp)
            return false
        }

        // 2. Armazenar tempo de início para validar timeout
        request.setAttribute("startTime", startTime)

        logger.debug("Request from IP {} - {} {}", clientIp, request.method, request.requestURI)
        return true
    }

    /**
     * Valida se o timeout foi excedido
     */
    override fun afterCompletion(
        request: HttpServletRequest,
        response: HttpServletResponse,
        handler: Any,
        ex: Exception?
    ) {
        val startTime = request.getAttribute("startTime") as? Long ?: return
        val duration = System.currentTimeMillis() - startTime
        val clientIp = getClientIp(request)

        if (duration > REQUEST_TIMEOUT_MS) {
            logger.warn("Request timeout for IP {}: {}ms > {}ms",
                clientIp, duration, REQUEST_TIMEOUT_MS)
        } else {
            logger.debug("Request completed in {}ms from IP {}", duration, clientIp)
        }
    }

    /**
     * Valida rate limiting usando Bucket4j
     */
    private fun checkRateLimit(
        clientIp: String,
        response: HttpServletResponse
    ): Boolean {
        val bucket = buckets.computeIfAbsent(clientIp) { createBucket() }

        if (bucket.tryConsume(1)) {
            response.setHeader("X-Rate-Limit-Remaining", RATE_LIMIT_COUNT.toString())
            return true
        }

        // Rate limit excedido
        response.status = HttpStatus.TOO_MANY_REQUESTS.value()
        response.contentType = "application/json"
        response.writer.write("""
            {
                "status": 429,
                "error": "Too Many Requests",
                "message": "Rate limit exceeded. Maximum 100 requests per minute allowed",
                "errorType": "RATE_LIMIT_EXCEEDED",
                "retryAfter": 60
            }
        """.trimIndent())
        return false
    }

    /**
     * Cria um bucket com limite de 100 requisições por minuto
     */
    private fun createBucket(): Bucket {
        val limit = Bandwidth.classic(
            RATE_LIMIT_COUNT,
            Refill.intervally(RATE_LIMIT_COUNT, Duration.ofMinutes(1))
        )
        return Bucket4j.builder()
            .addLimit(limit)
            .build()
    }

    /**
     * Extrai o IP do cliente (considera proxies)
     */
    private fun getClientIp(request: HttpServletRequest): String {
        val clientIp = request.getHeader("X-Forwarded-For")
            ?: request.getHeader("X-Real-IP")
            ?: request.remoteAddr

        return clientIp.split(",")[0].trim()
    }

    companion object {
        private const val RATE_LIMIT_COUNT = 100L  // requisições por minuto
        private const val REQUEST_TIMEOUT_MS = 30000L  // 30 segundos
    }
}



