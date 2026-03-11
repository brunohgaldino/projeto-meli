package com.hackerrank.sample.infrastructure.config

import com.hackerrank.sample.application.usecase.CompareProductsUseCase
import com.hackerrank.sample.domain.port.ComparisonPort
import com.hackerrank.sample.domain.port.ProductPersistencePort
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

/**
 * Configuração de beans da aplicação
 */
@Configuration
class ApplicationConfig {

    @Bean
    fun compareProductsUseCase(
        productPersistencePort: ProductPersistencePort,
        comparisonPort: ComparisonPort
    ): CompareProductsUseCase {
        return CompareProductsUseCase(productPersistencePort, comparisonPort)
    }
}

