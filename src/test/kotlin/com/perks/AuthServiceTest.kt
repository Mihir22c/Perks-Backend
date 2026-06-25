package com.perks

import com.perks.domain.User
import com.perks.dto.LoginRequest
import com.perks.dto.RegisterRequest
import com.perks.repository.UserRepository
import com.perks.security.JwtService
import com.perks.service.AuthService
import com.perks.web.EmailTakenException
import com.perks.web.InvalidCredentialsException
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.springframework.security.crypto.password.PasswordEncoder
import java.util.UUID

class AuthServiceTest {

    private val users = mockk<UserRepository>()
    private val encoder = mockk<PasswordEncoder>()
    private val jwt = mockk<JwtService>()
    private val service = AuthService(users, encoder, jwt)

    @Test
    fun `register issues a token for a new email`() {
        every { users.existsByEmail("a@b.com") } returns false
        every { encoder.encode("password123") } returns "HASHED"
        every { users.save(any()) } answers {
            (firstArg<User>())
        }
        every { jwt.generate("a@b.com") } returns "jwt-token"

        val result = service.register(RegisterRequest("A@B.com", "password123"))

        assertEquals("jwt-token", result.token)
        assertEquals("a@b.com", result.email)
    }

    @Test
    fun `register rejects an email that already exists`() {
        every { users.existsByEmail("taken@b.com") } returns true
        assertThrows<EmailTakenException> {
            service.register(RegisterRequest("taken@b.com", "password123"))
        }
    }

    @Test
    fun `login rejects a wrong password`() {
        val user = User(email = "a@b.com", passwordHash = "HASHED", id = UUID.randomUUID())
        every { users.findByEmail("a@b.com") } returns user
        every { encoder.matches("wrong", "HASHED") } returns false

        assertThrows<InvalidCredentialsException> {
            service.login(LoginRequest("a@b.com", "wrong"))
        }
    }
}
