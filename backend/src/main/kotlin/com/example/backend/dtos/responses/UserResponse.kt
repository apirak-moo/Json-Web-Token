package com.example.backend.dtos.responses

import com.example.backend.models.Role
import java.util.UUID

data class UserResponse(
    val id: UUID,
    val email: String,
    val role: Role
)
