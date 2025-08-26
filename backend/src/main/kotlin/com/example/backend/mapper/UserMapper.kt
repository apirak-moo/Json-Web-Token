package com.example.backend.mapper

import com.example.backend.dtos.responses.UserResponse
import com.example.backend.models.User
import org.mapstruct.Mapper

@Mapper(componentModel = "spring")
interface UserMapper {
    fun toUserResponse(user: User): UserResponse
    fun toListUserResponse(users: List<User>): List<UserResponse>
}