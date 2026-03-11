package com.hackerrank.sample.domain.exception

/**
 * Exceção de domínio para quando um produto não é encontrado
 */
class ProductNotFoundException(
    val productId: Long,
    message: String = "Product with ID $productId not found"
) : DomainException(message)

