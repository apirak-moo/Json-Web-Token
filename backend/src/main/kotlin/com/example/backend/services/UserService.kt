package com.example.backend.services

import com.example.backend.dtos.requests.CreateUserRequest
import com.example.backend.dtos.requests.UpdateUserRequest
import com.example.backend.exceptions.ResourceConflictException
import com.example.backend.exceptions.ResourceNotFoundException
import com.example.backend.models.User
import com.example.backend.repositories.UserRepo
import jakarta.transaction.Transactional
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class UserService(private val userRepo: UserRepo, private val passwordEncoder: PasswordEncoder) {

    fun getAllUsers(): List<User> = userRepo.findAll()

    fun getUserById(id: UUID): User = userRepo.findById(id).orElseThrow { ResourceNotFoundException("User with id $id not found") }

    @Transactional
    fun createUser(request: CreateUserRequest): User {
        if (userRepo.existsByEmail(request.email)) throw ResourceConflictException("Email ${request.email} is already in use")
        val user = User(id = null, request.email, passwordEncoder.encode(request.password), request.role)
        return userRepo.save(user)
    }

    @Transactional
    fun updateUserById(id: UUID, request: UpdateUserRequest): User {
        val user: User = userRepo.findById(id).orElseThrow { ResourceNotFoundException("User with id $id not found") }
        if (userRepo.existsByEmailAndIdNot(request.email , id)) throw ResourceConflictException("Email ${request.email} is already in use")
        user.email = request.email
        user.password = passwordEncoder.encode(request.password)
        user.role = request.role
        return userRepo.save(user)
    }

    @Transactional
    fun deleteUserById(id: UUID): Boolean {
        if (!userRepo.existsById(id)) throw ResourceNotFoundException("User with id $id not found")
        userRepo.deleteById(id)
        return true
    }

}