package com.hackerrank.sample.infrastructure.adapter.http.response

import com.hackerrank.sample.domain.model.Product
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ProductDTOTest {

    @Test
    fun `fromDomain should map all fields correctly`() {
        val product = Product(
            id = 42L,
            name = "Test Product",
            description = "A product for testing",
            price = 123.45,
            imageUrl = "http://img.com/test.png",
            rating = 4.7,
            ratingCount = 99,
            category = "TestCategory",
            inStock = true
        )

        val dto = ProductDTO.fromDomain(product)

        assertEquals(product.id, dto.id)
        assertEquals(product.name, dto.name)
        assertEquals(product.description, dto.description)
        assertEquals(product.price, dto.price)
        assertEquals(product.imageUrl, dto.imageUrl)
        assertEquals(product.rating, dto.rating)
        assertEquals(product.ratingCount, dto.ratingCount)
        assertEquals(product.category, dto.category)
        assertEquals(product.inStock, dto.inStock)
    }
}