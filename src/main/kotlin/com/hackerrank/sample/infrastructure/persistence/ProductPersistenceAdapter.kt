package com.hackerrank.sample.infrastructure.persistence

import com.hackerrank.sample.domain.model.Product
import com.hackerrank.sample.domain.port.ProductPersistencePort
import org.slf4j.LoggerFactory
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component
import java.util.*

/**
 * Repository JPA para produtos
 */
interface ProductJpaRepository : JpaRepository<Product, Long>

/**
 * Adaptador de persistência que implementa o port
 * Responsável pela comunicação com o banco de dados
 */
@Component
class ProductPersistenceAdapter(
    private val jpaRepository: ProductJpaRepository
) : ProductPersistencePort {

    private val logger = LoggerFactory.getLogger(javaClass)

    override fun findById(id: Long): Optional<Product> {
        logger.debug("Fetching product by ID: {}", id)
        val product = jpaRepository.findById(id)
        if (product.isPresent) {
            logger.debug("Product found: id={}, name={}", id, product.get().name)
        } else {
            logger.debug("Product not found: id={}", id)
        }
        return product
    }

    override fun findAll(): List<Product> {
        logger.debug("Fetching all products")
        val products = jpaRepository.findAll()
        logger.debug("Found {} products", products.size)
        return products
    }

    override fun save(product: Product): Product {
        logger.info("Saving product: name={}", product.name)
        val saved = jpaRepository.save(product)
        logger.info("Product saved successfully: id={}, name={}", saved.id, saved.name)
        return saved
    }

    override fun delete(id: Long) {
        logger.info("Deleting product: id={}", id)
        jpaRepository.deleteById(id)
        logger.info("Product deleted successfully: id={}", id)
    }
}

