package com.perks.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "offers")
class Offer(
    @Column(nullable = false)
    var title: String,

    @Column(nullable = false)
    var merchant: String,

    @Column(columnDefinition = "text")
    var description: String? = null,

    var imageUrl: String? = null,

    var discountPercent: Int? = null,

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column(nullable = false, updatable = false)
    val createdAt: Instant = Instant.now(),
)
