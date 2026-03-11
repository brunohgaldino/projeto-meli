package com.hackerrank.sample.infrastructure.adapter.http.response

import com.hackerrank.sample.domain.model.Product

data class ProductDTO(
    val id: Long,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val rating: Double,
    val ratingCount: Int,
    val category: String,
    val inStock: Boolean,
    val specifications: Map<String, String> = emptyMap()
) {
    companion object {
        fun fromDomain(product: Product): ProductDTO = ProductDTO(
            id = product.id,
            name = product.name,
            description = product.description,
            price = product.price,
            imageUrl = product.imageUrl,
            rating = product.rating,
            ratingCount = product.ratingCount,
            category = product.category,
            inStock = product.inStock,
            specifications = product.specifications
        )
    }
}

