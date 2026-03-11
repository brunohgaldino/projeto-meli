package com.hackerrank.sample.application.usecase

import com.hackerrank.sample.domain.exception.ProductNotFoundException
import com.hackerrank.sample.domain.model.ProductComparison
import com.hackerrank.sample.domain.port.ComparisonPort
import com.hackerrank.sample.domain.port.ProductPersistencePort
import org.slf4j.LoggerFactory

/**
 * Use case para comparar dois produtos
 * Responsável por orquestrar a lógica de negócio de comparação
 */
class CompareProductsUseCase(
    private val productPersistencePort: ProductPersistencePort,
    private val comparisonPort: ComparisonPort
) {

    private val logger = LoggerFactory.getLogger(javaClass)

    /**
     * Executa a comparação entre dois produtos
     * Cache: 5 minutos (configurado em application.yml)
     *
     * @param productId1 ID do primeiro produto
     * @param productId2 ID do segundo produto
     * @return ProductComparison com os dados da comparação
     * @throws ProductNotFoundException se algum produto não for encontrado
     * @throws IllegalArgumentException se os IDs forem iguais
     */
    fun execute(productId1: Long, productId2: Long): ProductComparison {
        logger.info("Starting product comparison: productId1={}, productId2={}", productId1, productId2)

        if (productId1 == productId2) {
            logger.warn("Attempted to compare a product with itself: {}", productId1)
            throw IllegalArgumentException("Cannot compare a product with itself")
        }

        logger.debug("Fetching product with ID: {}", productId1)
        val product1 = productPersistencePort.findById(productId1)
            .orElseThrow {
                logger.error("Product not found: {}", productId1)
                ProductNotFoundException(productId1)
            }

        logger.debug("Fetching product with ID: {}", productId2)
        val product2 = productPersistencePort.findById(productId2)
            .orElseThrow {
                logger.error("Product not found: {}", productId2)
                ProductNotFoundException(productId2)
            }

        logger.info("Products fetched successfully: {} vs {}", product1.name, product2.name)

        val comparison = comparisonPort.compare(product1, product2)

        logger.info(
            "Product comparison completed successfully. Price difference: {}, Rating difference: {}",
            comparison.priceDifference, comparison.ratingDifference
        )

        return comparison
    }
}

