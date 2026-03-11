package com.hackerrank.sample.infrastructure.config

import com.hackerrank.sample.application.usecase.CompareProductsUseCase
import com.hackerrank.sample.domain.port.ComparisonPort
import com.hackerrank.sample.domain.port.ProductPersistencePort
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ApplicationConfigTest {

    @Test
    fun `compareProductsUseCase bean creation`() {
        val cfg = ApplicationConfig()
        val bean = cfg.compareProductsUseCase(object : ProductPersistencePort {
            override fun findById(id: Long) = java.util.Optional.empty<com.hackerrank.sample.domain.model.Product>()
            override fun findAll() = emptyList<com.hackerrank.sample.domain.model.Product>()
            override fun save(product: com.hackerrank.sample.domain.model.Product) = product
            override fun delete(id: Long) {}
        }, object : ComparisonPort {
            override fun compare(product1: com.hackerrank.sample.domain.model.Product, product2: com.hackerrank.sample.domain.model.Product) = com.hackerrank.sample.domain.model.ProductComparison(product1, product2)
        })

        assertNotNull(bean)
        assertTrue(bean is CompareProductsUseCase)
    }
}
