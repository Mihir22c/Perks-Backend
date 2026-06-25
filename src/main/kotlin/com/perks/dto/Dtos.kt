package com.perks.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.util.UUID

// ---- Offers ----
data class OfferDto(
    val id: UUID,
    val title: String,
    val merchant: String,
    val description: String?,
    val imageUrl: String?,
    val discountPercent: Int?,
)

// ---- Cards ----
data class CardDto(
    val id: UUID,
    val storeName: String,
    val colorHex: String?,
)

data class CreateCardRequest(
    @field:NotBlank(message = "storeName must not be blank")
    val storeName: String,
    val colorHex: String? = null,
)

// ---- Auth ----
data class RegisterRequest(
    @field:Email(message = "must be a valid email")
    @field:NotBlank
    val email: String,
    @field:NotBlank
    @field:Size(min = 8, message = "password must be at least 8 characters")
    val password: String,
)

data class LoginRequest(
    @field:NotBlank val email: String,
    @field:NotBlank val password: String,
)

data class AuthResponse(
    val token: String,
    val email: String,
)

data class ApiError(
    val status: Int,
    val error: String,
    val message: String?,
)
