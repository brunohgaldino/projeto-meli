package com.hackerrank.sample.application.usecase

import com.hackerrank.sample.domain.exception.ProductNotFoundException
import com.hackerrank.sample.domain.model.Product
import com.hackerrank.sample.domain.model.ProductComparison
import com.hackerrank.sample.domain.port.ComparisonPort
import com.hackerrank.sample.domain.port.ProductPersistencePort
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever
import java.util.*

class CompareProductsUseCaseTest {

    @Mock
    private lateinit var persistencePort: ProductPersistencePort

    @Mock
    private lateinit var comparisonPort: ComparisonPort

    private lateinit var useCase: CompareProductsUseCase

    @BeforeEach
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        useCase = CompareProductsUseCase(persistencePort, comparisonPort)
    }

    @Test
    fun `should compare two products successfully`() {
        // Arrange
        val product1 = Product(
            id = 1L,
            name = "iPhone 15 Pro",
            description = "Smartphone topo de linha",
            price = 3999.00,
            imageUrl = "http://example.com/iphone.jpg",
            rating = 4.8,
            ratingCount = 2543,
            category = "Smartphones",
            inStock = true
        )

        val product2 = Product(
            id = 2L,
            name = "Samsung Galaxy S24",
            description = "Smartphone flagship",
            price = 3999.00,
            imageUrl = "http://example.com/samsung.jpg",
            rating = 4.7,
            ratingCount = 1892,
            category = "Smartphones",
            inStock = true
        )

        val comparison = ProductComparison(product1, product2)

        whenever(persistencePort.findById(1L)).thenReturn(Optional.of(product1))
        whenever(persistencePort.findById(2L)).thenReturn(Optional.of(product2))
        whenever(comparisonPort.compare(product1, product2)).thenReturn(comparison)

        // Act
        val result = useCase.execute(1L, 2L)

        // Assert
        assertEquals(comparison.product1.id, result.product1.id)
        assertEquals(comparison.product2.id, result.product2.id)
    }

    @Test
    fun `should throw exception when product1 not found`() {
        // Arrange
        whenever(persistencePort.findById(1L)).thenReturn(Optional.empty())

        // Act & Assert
        assertThrows<ProductNotFoundException> {
            useCase.execute(1L, 2L)
        }
    }

    @Test
    fun `should throw exception when product2 not found`() {
        // Arrange
        val product1 = Product(
            id = 1L,
            name = "iPhone 15 Pro",
            description = "Smartphone topo de linha",
            price = 3999.00,
            imageUrl = "http://example.com/iphone.jpg",
            rating = 4.8,
            ratingCount = 2543,
            category = "Smartphones",
            inStock = true
        )

        whenever(persistencePort.findById(1L)).thenReturn(Optional.of(product1))
        whenever(persistencePort.findById(2L)).thenReturn(Optional.empty())

        // Act & Assert
        assertThrows<ProductNotFoundException> {
            useCase.execute(1L, 2L)
        }
    }

    @Test
    fun `should throw exception when comparing same product`() {
        // Act & Assert
        assertThrows<IllegalArgumentException> {
            useCase.execute(1L, 1L)
        }
    }
}

