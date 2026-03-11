package com.hackerrank.sample.domain.port

import com.hackerrank.sample.domain.model.Product
import java.util.*

/**
 * Port de saída para persistência de produtos
 */
interface ProductPersistencePort {
    fun findById(id: Long): Optional<Product>
    fun findAll(): List<Product>
    fun save(product: Product): Product
    fun delete(id: Long)
}

