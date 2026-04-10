package com.example.ejemplokotlin.security


import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

class JwtFilter(private val jwtUtil: JwtUtil) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val header = request.getHeader("Authorization")

        if (header != null && header.startsWith("Bearer ")) {
            val token = header.substring(7)
            try {
                val email = jwtUtil.validarToken(token)
                val rol   = jwtUtil.getRol(token)

                // Spring Security espera "ROLE_Administrador", "ROLE_Bodeguero", etc.
                val authorities = listOf(SimpleGrantedAuthority("ROLE_$rol"))

                SecurityContextHolder.getContext().authentication =
                    UsernamePasswordAuthenticationToken(email, null, authorities)

            } catch (e: Exception) {
                response.status = HttpServletResponse.SC_FORBIDDEN
                return
            }
        }
        filterChain.doFilter(request, response)
    }
}