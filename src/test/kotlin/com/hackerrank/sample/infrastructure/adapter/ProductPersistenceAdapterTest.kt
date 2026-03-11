package com.hackerrank.sample.infrastructure.persistence

import com.hackerrank.sample.domain.model.Product
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.doNothing
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.util.*

class ProductPersistenceAdapterTest {

    @Mock
    private lateinit var jpaRepository: ProductJpaRepository

    private lateinit var adapter: ProductPersistenceAdapter

    @BeforeEach
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        adapter = ProductPersistenceAdapter(jpaRepository)
    }

    @Test
    fun `should return product when found by id`() {
        val product = Product(
            id = 1L,
            name = "Test",
            description = "desc",
            price = 10.0,
            imageUrl = "",
            rating = 4.0,
            ratingCount = 1,
            category = "cat",
            inStock = true
        )
        whenever(jpaRepository.findById(1L)).thenReturn(Optional.of(product))

        val result = adapter.findById(1L)

        assertTrue(result.isPresent)
        assertEquals(product, result.get())
        verify(jpaRepository).findById(1L)
    }

    @Test
    fun `should return empty when product not found by id`() {
        whenever(jpaRepository.findById(2L)).thenReturn(Optional.empty())

        val result = adapter.findById(2L)

        assertFalse(result.isPresent)
        verify(jpaRepository).findById(2L)
    }

    @Test
    fun `should return all products`() {
        val products = listOf(
            Product(
                id = 1L,
                name = "A",
                description = "desc",
                price = 10.0,
                imageUrl = "",
                rating = 4.0,
                ratingCount = 1,
                category = "cat",
                inStock = true
            ),
            Product(
                id = 2L,
                name = "B",
                description = "desc",
                price = 20.0,
                imageUrl = "",
                rating = 4.5,
                ratingCount = 2,
                category = "cat",
                inStock = false
            )
        )
        whenever(jpaRepository.findAll()).thenReturn(products)

        val result = adapter.findAll()

        assertEquals(products, result)
        verify(jpaRepository).findAll()
    }

    @Test
    fun `should save product and return saved instance`() {
        val productToSave = Product(
            id = 0L,
            name = "ToSave",
            description = "desc",
            price = 10.0,
            imageUrl = "",
            rating = 4.0,
            ratingCount = 1,
            category = "cat",
            inStock = true
        )
        val savedProduct = productToSave.copy(id = 99L)
        whenever(jpaRepository.save(productToSave)).thenReturn(savedProduct)

        val result = adapter.save(productToSave)

        assertEquals(savedProduct, result)
        verify(jpaRepository).save(productToSave)
    }

    @Test
    fun `should delete product by id`() {
        doNothing().whenever(jpaRepository).deleteById(5L)

        adapter.delete(5L)

        verify(jpaRepository).deleteById(5L)
    }
}