package com.hackerrank.sample.domain.model

data class ProductComparison(
    val product1: Product,
    val product2: Product,
    val priceDifference: Double = kotlin.math.abs(product1.price - product2.price),
    val ratingDifference: Double = kotlin.math.abs(product1.rating - product2.rating),
    val cheaperProduct: Product = if (product1.price <= product2.price) product1 else product2,
    val higherRatedProduct: Product = if (product1.rating >= product2.rating) product1 else product2
)

