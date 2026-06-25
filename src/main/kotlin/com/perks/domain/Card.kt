package com.perks.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

/**
 * Loyalty-card metadata that syncs across a user's devices.
 *
 * The actual card *number* is intentionally NOT stored here. It lives only in
 * the device's secure storage (Keychain on iOS, encrypted prefs on Android).
 * The backend keeps only non-sensitive metadata (store name, colour), so the
 * secret never reaches the server -- the same principle the app applies on-device.
 */
@Entity
@Table(name = "cards")
class Card(
    @Column(nullable = false)
    var storeName: String,

    var colorHex: String? = null,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User,

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column(nullable = false, updatable = false)
    val createdAt: Instant = Instant.now(),
)
