package com.hackerrank.sample.infrastructure.adapter.http.response

import com.hackerrank.sample.domain.model.ProductComparison
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Locale

data class ProductComparisonResponse(
    @JsonProperty("product_1")
    val product1: ProductDTO,

    @JsonProperty("product_2")
    val product2: ProductDTO,

    @JsonProperty("price_difference")
    val priceDifference: Double,

    @JsonProperty("rating_difference")
    val ratingDifference: Double,

    @JsonProperty("cheaper_product")
    val cheaperProduct: ProductDTO,

    @JsonProperty("higher_rated_product")
    val higherRatedProduct: ProductDTO
) {
    companion object {
        fun fromDomain(comparison: ProductComparison): ProductComparisonResponse = ProductComparisonResponse(
            product1 = ProductDTO.fromDomain(comparison.product1),
            product2 = ProductDTO.fromDomain(comparison.product2),
            priceDifference = String.format(Locale.US,"%.2f", comparison.priceDifference).toDouble(),
            ratingDifference = String.format(Locale.US,"%.2f", comparison.ratingDifference).toDouble(),
            cheaperProduct = ProductDTO.fromDomain(comparison.cheaperProduct),
            higherRatedProduct = ProductDTO.fromDomain(comparison.higherRatedProduct)
        )
    }
}

