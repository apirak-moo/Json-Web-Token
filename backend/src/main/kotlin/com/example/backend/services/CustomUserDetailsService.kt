package com.example.backend.services

import com.example.backend.repositories.UserRepo
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class CustomUserDetailsService(private val userRepo: UserRepo): UserDetailsService {
    override fun loadUserByUsername(username: String): UserDetails? {
        val user = userRepo.findByEmail(username) ?: throw UsernameNotFoundException("User not found")
        return User.withUsername(user.email)
            .password(user.password)
            .roles(user.role.toString())
            .build()
    }
}