package com.hackerrank.sample.infrastructure.adapter.http

import com.hackerrank.sample.application.usecase.CompareProductsUseCase
import com.hackerrank.sample.domain.model.Product
import com.hackerrank.sample.domain.model.ProductComparison
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.springframework.http.ResponseEntity

class ProductComparisonControllerUnitTest {

    private val useCase: CompareProductsUseCase = mock()
    private val controller = ProductComparisonController(useCase)

    @Test
    fun `compareProducts returns correct response entity`() {
        val p1 = Product(id = 1L, name = "A", description = "d1", price = 10.0, imageUrl = "", rating = 4.0, ratingCount = 1, category = "c", inStock = true)
        val p2 = Product(id = 2L, name = "B", description = "d2", price = 20.0, imageUrl = "", rating = 4.5, ratingCount = 1, category = "c", inStock = true)
        val comparison = ProductComparison(p1, p2)

        whenever(useCase.execute(1L, 2L)).thenReturn(comparison)

        val response: ResponseEntity<*> = controller.compareProducts(1L, 2L)

        assertEquals(200, response.statusCodeValue)
        val body = response.body
        assertNotNull(body)
    }

    @Test
    fun `home returns running status`() {
        val response = controller.home()
        assertEquals(200, response.statusCodeValue)
        val body = response.body
        assertNotNull(body)
        assertEquals("Product Comparison API", body!!["message"])
    }
}

