package com.example.backend.controllers

import com.example.backend.dtos.requests.CreateUserRequest
import com.example.backend.dtos.requests.UpdateUserRequest
import com.example.backend.dtos.responses.UserResponse
import com.example.backend.mapper.UserMapper
import com.example.backend.services.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.net.URI
import java.util.UUID

@RequestMapping("/users")
@RestController
class UserController(private val userService: UserService, private val userMapper: UserMapper) {

    @GetMapping
    fun getAllUsers(): ResponseEntity<List<UserResponse>> = ResponseEntity.ok(userMapper.toListUserResponse(userService.getAllUsers()))

    @GetMapping("/{id}")
    fun getUserById(@PathVariable id: UUID): ResponseEntity<UserResponse> = ResponseEntity.ok(userMapper.toUserResponse(userService.getUserById(id)))

    @PostMapping
    fun createUser(@RequestBody request: CreateUserRequest): ResponseEntity<UserResponse> =
        userService.createUser(request).let { user ->
            val uri = URI.create("/user/${user.id}")
            ResponseEntity.created(uri).body(userMapper.toUserResponse(user))
        }

    @PutMapping("/{id}")
    fun updateUserById(@PathVariable id: UUID, @RequestBody request: UpdateUserRequest): ResponseEntity<UserResponse> =
        userService.updateUserById(id, request).let { user ->
            ResponseEntity.ok(userMapper.toUserResponse(user))
        }

    @DeleteMapping
    fun deleteUserById(@PathVariable id: UUID): ResponseEntity<Void> {
        return  if(userService.deleteUserById(id))
                    ResponseEntity.ok().build()
                else
                    ResponseEntity.notFound().build()
    }

}