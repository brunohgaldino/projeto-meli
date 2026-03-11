package com.hackerrank.sample.infrastructure.service

import com.hackerrank.sample.domain.model.Product
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ComparisonAdapterTest {

    private val adapter = ComparisonAdapter()

    @Test
    fun `compare should produce ProductComparison with correct derived fields`() {
        val p1 = Product(id = 1L, name = "A", description = "d1", price = 10.0, imageUrl = "", rating = 4.0, ratingCount = 10, category = "c", inStock = true)
        val p2 = Product(id = 2L, name = "B", description = "d2", price = 20.0, imageUrl = "", rating = 4.5, ratingCount = 5, category = "c", inStock = false)

        val result = adapter.compare(p1, p2)

        assertEquals(10.0, result.priceDifference)
        assertEquals(0.5, result.ratingDifference)
        assertEquals(p1, result.cheaperProduct)
        assertEquals(p2, result.higherRatedProduct)
    }
}

