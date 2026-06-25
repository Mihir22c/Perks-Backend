package com.perks.security

import com.perks.repository.UserRepository
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

/**
 * Reads "Authorization: Bearer <jwt>", validates it, and (if valid) puts the
 * authenticated user's id into the SecurityContext as the principal. Controllers
 * then receive it via @AuthenticationPrincipal userId: UUID.
 */
@Component
class JwtAuthFilter(
    private val jwtService: JwtService,
    private val userRepository: UserRepository,
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        val header = request.getHeader("Authorization")
        if (header != null && header.startsWith("Bearer ")) {
            val token = header.removePrefix("Bearer ").trim()
            val email = jwtService.extractEmail(token)
            if (email != null && SecurityContextHolder.getContext().authentication == null) {
                val user = userRepository.findByEmail(email)
                if (user?.id != null) {
                    val auth = UsernamePasswordAuthenticationToken(user.id, null, emptyList())
                    auth.details = WebAuthenticationDetailsSource().buildDetails(request)
                    SecurityContextHolder.getContext().authentication = auth
                }
            }
        }
        filterChain.doFilter(request, response)
    }
}
