package com.hackerrank.sample.infrastructure.adapter.http

import com.hackerrank.sample.application.usecase.CompareProductsUseCase
import com.hackerrank.sample.infrastructure.adapter.http.response.ProductComparisonResponse
import jakarta.validation.constraints.Positive
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * Controller REST para comparação de produtos
 * Implementa o adapter HTTP para a API de comparação de produtos
 */
@RestController
@RequestMapping("/api/v1/products")
class ProductComparisonController(
    private val compareProductsUseCase: CompareProductsUseCase
) {

    private val logger = LoggerFactory.getLogger(javaClass)

    /**
     * Endpoint para comparar dois produtos
     *
     * @param productId1 ID do primeiro produto a comparar (deve ser positivo)
     * @param productId2 ID do segundo produto a comparar (deve ser positivo)
     * @return ResponseEntity com os dados da comparação
     */
    @GetMapping("/compare")
    fun compareProducts(
        @RequestParam(name = "id1") @Positive(message = "Product ID 1 must be positive") productId1: Long,
        @RequestParam(name = "id2") @Positive(message = "Product ID 2 must be positive") productId2: Long
    ): ResponseEntity<ProductComparisonResponse> {
        logger.info("Received comparison request: productId1={}, productId2={}", productId1, productId2)

        val startTime = System.currentTimeMillis()
        val comparison = compareProductsUseCase.execute(productId1, productId2)
        val response = ProductComparisonResponse.fromDomain(comparison)

        val duration = System.currentTimeMillis() - startTime
        logger.info("Comparison completed in {}ms. Response status: 200", duration)

        return ResponseEntity.ok(response)
    }

    /**
     * Health check endpoint
     * @return Status da API
     */
    @GetMapping("/")
    fun home(): ResponseEntity<Map<String, String>> {
        logger.debug("Health check endpoint called")
        return ResponseEntity.ok(
            mapOf(
                "message" to "Product Comparison API",
                "version" to "1.0.0",
                "status" to "running"
            )
        )
    }
}



