package com.hackerrank.sample.infrastructure.service

import com.hackerrank.sample.domain.model.Product
import com.hackerrank.sample.domain.model.ProductComparison
import com.hackerrank.sample.domain.port.ComparisonPort
import org.springframework.stereotype.Component

/**
 * Adaptador de comparação de produtos
 */
@Component
class ComparisonAdapter : ComparisonPort {

    override fun compare(product1: Product, product2: Product): ProductComparison {
        return ProductComparison(
            product1 = product1,
            product2 = product2
        )
    }
}

