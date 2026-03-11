package com.hackerrank.sample.infrastructure.adapter.http.response

import com.hackerrank.sample.domain.model.Product
import com.hackerrank.sample.domain.model.ProductComparison
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ProductComparisonResponseTest {

    @Test
    fun `fromDomain should map all fields correctly`() {
        val p1 = Product(
            id = 1L,
            name = "A",
            description = "desc1",
            price = 10.0,
            imageUrl = "img1",
            rating = 4.0,
            ratingCount = 10,
            category = "cat",
            inStock = true
        )
        val p2 = Product(
            id = 2L,
            name = "B",
            description = "desc2",
            price = 20.0,
            imageUrl = "img2",
            rating = 4.5,
            ratingCount = 5,
            category = "cat",
            inStock = false
        )
        val comparison = ProductComparison(p1, p2)

        val response = ProductComparisonResponse.fromDomain(comparison)

        assertEquals(p1.id, response.product1.id)
        assertEquals(p2.id, response.product2.id)
        assertEquals(10.00, response.priceDifference)
        assertEquals(0.50, response.ratingDifference)
        assertEquals(p1.id, response.cheaperProduct.id)
        assertEquals(p2.id, response.higherRatedProduct.id)
    }
}