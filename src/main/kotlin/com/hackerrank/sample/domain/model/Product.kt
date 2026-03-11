package com.hackerrank.sample.domain.model

import jakarta.persistence.*

@Entity
@Table(name = "products")
data class Product(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String = "",

    @Column(nullable = false)
    val description: String = "",

    @Column(nullable = false)
    val price: Double = 0.0,

    @Column(name = "image_url")
    val imageUrl: String = "",

    @Column(nullable = false)
    val rating: Double = 0.0,

    @Column(name = "rating_count")
    val ratingCount: Int = 0,

    @Column(nullable = false)
    val category: String = "",

    @Column(name = "in_stock")
    val inStock: Boolean = true,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: Long = System.currentTimeMillis(),

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "product_specifications", joinColumns = [JoinColumn(name = "product_id")])
    @MapKeyColumn(name = "spec_key")
    @Column(name = "spec_value")
    val specifications: Map<String, String> = emptyMap()
)

