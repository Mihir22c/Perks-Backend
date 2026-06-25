package com.perks.service

import com.perks.domain.User
import com.perks.dto.AuthResponse
import com.perks.dto.LoginRequest
import com.perks.dto.RegisterRequest
import com.perks.repository.UserRepository
import com.perks.security.JwtService
import com.perks.web.EmailTakenException
import com.perks.web.InvalidCredentialsException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
) {
    @Transactional
    fun register(req: RegisterRequest): AuthResponse {
        val email = req.email.lowercase().trim()
        if (userRepository.existsByEmail(email)) throw EmailTakenException(email)
        val user = userRepository.save(
            User(email = email, passwordHash = passwordEncoder.encode(req.password)),
        )
        return AuthResponse(token = jwtService.generate(user.email), email = user.email)
    }

    @Transactional(readOnly = true)
    fun login(req: LoginRequest): AuthResponse {
        val email = req.email.lowercase().trim()
        val user = userRepository.findByEmail(email) ?: throw InvalidCredentialsException()
        if (!passwordEncoder.matches(req.password, user.passwordHash)) {
            throw InvalidCredentialsException()
        }
        return AuthResponse(token = jwtService.generate(user.email), email = user.email)
    }
}
