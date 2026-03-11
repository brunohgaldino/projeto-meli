package com.hackerrank.sample.infrastructure.config

import com.hackerrank.sample.infrastructure.persistence.ProductJpaRepository
import org.junit.jupiter.api.Test
import org.mockito.kotlin.*

class DataLoaderConfigTest {

    @Test
    fun `dataLoader should save initial products`() {
        val repository: ProductJpaRepository = mock()
        val config = DataLoaderConfig()

        val runner = config.dataLoader(repository)
        runner.run()

        // verify that saveAll was called once with a list of products (explicit type to avoid inference issues)
        verify(repository).saveAll(any<List<com.hackerrank.sample.domain.model.Product>>())
    }
}
