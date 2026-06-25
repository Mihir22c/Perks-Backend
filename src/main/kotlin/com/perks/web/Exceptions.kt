package com.perks.web

import java.util.UUID

class EmailTakenException(email: String) :
    RuntimeException("Email already registered: $email")

class InvalidCredentialsException :
    RuntimeException("Invalid email or password")

class CardNotFoundException(id: UUID) :
    RuntimeException("Card not found: $id")
