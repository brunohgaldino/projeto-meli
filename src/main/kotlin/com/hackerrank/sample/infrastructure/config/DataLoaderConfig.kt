package com.hackerrank.sample.infrastructure.config

import com.hackerrank.sample.domain.model.Product
import com.hackerrank.sample.infrastructure.persistence.ProductJpaRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

/**
 * Configuração de dados iniciais no banco de dados
 */
@Configuration
class DataLoaderConfig {

    @Bean
    fun dataLoader(repository: ProductJpaRepository) = CommandLineRunner {
        // Produtos de exemplo para teste
        val products = listOf(
            Product(
                name = "iPhone 15 Pro",
                description = "Smartphone topo de linha com processador A17 Pro, câmera avançada e design premium",
                price = 3999.00,
                imageUrl = "https://images.apple.com/iphone-15-pro/",
                rating = 4.8,
                ratingCount = 2543,
                category = "Smartphones",
                inStock = true
            ),
            Product(
                name = "Samsung Galaxy S24 Ultra",
                description = "Smartphone flagship com tela AMOLED 6.8\", câmera 200MP e bateria 5000mAh",
                price = 3999.00,
                imageUrl = "https://images.samsung.com/s24-ultra/",
                rating = 4.7,
                ratingCount = 1892,
                category = "Smartphones",
                inStock = true
            ),
            Product(
                name = "Google Pixel 8 Pro",
                description = "Smartphone com IA integrada, câmera computacional e Tensor 3",
                price = 2999.00,
                imageUrl = "https://images.google.com/pixel-8-pro/",
                rating = 4.6,
                ratingCount = 1456,
                category = "Smartphones",
                inStock = true
            ),
            Product(
                name = "MacBook Pro 16\"",
                description = "Laptop profissional com chip M3 Max, 36GB RAM e SSD 1TB",
                price = 6999.00,
                imageUrl = "https://images.apple.com/macbook-pro/",
                rating = 4.9,
                ratingCount = 876,
                category = "Notebooks",
                inStock = true
            ),
            Product(
                name = "Samsung Galaxy Tab S9",
                description = "Tablet premium com tela AMOLED 14.6\", processador Snapdragon 8 Gen 2",
                price = 1899.00,
                imageUrl = "https://images.samsung.com/galaxy-tab-s9/",
                rating = 4.5,
                ratingCount = 734,
                category = "Tablets",
                inStock = true
            ),
            Product(
                name = "iPad Pro 12.9\"",
                description = "Tablet com M2, tela Liquid Retina XDR e Apple Pencil suportado",
                price = 2199.00,
                imageUrl = "https://images.apple.com/ipad-pro/",
                rating = 4.8,
                ratingCount = 1205,
                category = "Tablets",
                inStock = true
            ),
            Product(
                name = "Sony WH-1000XM5",
                description = "Fone de ouvido com cancelamento de ruído, áudio Hi-Res e bateria 30h",
                price = 399.00,
                imageUrl = "https://images.sony.com/wh1000xm5/",
                rating = 4.7,
                ratingCount = 3421,
                category = "Áudio",
                inStock = true
            ),
            Product(
                name = "Apple AirPods Pro 2",
                description = "Fones intra-auriculares com cancelamento adaptativo e áudio espacial",
                price = 249.00,
                imageUrl = "https://images.apple.com/airpods-pro/",
                rating = 4.6,
                ratingCount = 2876,
                category = "Áudio",
                inStock = true
            ),
            Product(
                name = "Samsung 65\" QN90D OLED",
                description = "TV OLED 4K com painel 165Hz, processamento upscaling IA",
                price = 2499.00,
                imageUrl = "https://images.samsung.com/qn90d-oled/",
                rating = 4.8,
                ratingCount = 567,
                category = "TVs",
                inStock = false
            ),
            Product(
                name = "LG C4 OLED 55\"",
                description = "TV OLED com processador a9 Gen 7, suporte 144Hz para gaming",
                price = 2199.00,
                imageUrl = "https://images.lg.com/c4-oled/",
                rating = 4.7,
                ratingCount = 456,
                category = "TVs",
                inStock = true
            )
        )

        repository.saveAll(products)
        println("✓ ${products.size} produtos iniciais carregados com sucesso!")
    }
}

