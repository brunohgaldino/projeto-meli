package com.hackerrank.sample.domain.port

import com.hackerrank.sample.domain.model.Product
import com.hackerrank.sample.domain.model.ProductComparison

/**
 * Port de saída para serviço de comparação
 */
interface ComparisonPort {
    fun compare(product1: Product, product2: Product): ProductComparison
}

