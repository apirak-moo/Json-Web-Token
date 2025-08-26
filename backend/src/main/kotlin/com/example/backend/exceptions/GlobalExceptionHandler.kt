package com.example.backend.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import java.net.URI

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleNotFound(ex: ResourceNotFoundException): ProblemDetail {
        val problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND)
        problem.title = "Resource Not Found"
        problem.detail = ex.message
        problem.type = URI.create("/errors/resource-not-found")
        return problem
    }

    @ExceptionHandler(ResourceConflictException::class)
    fun handleConflict(ex: ResourceConflictException): ProblemDetail {
        val problem = ProblemDetail.forStatus(HttpStatus.CONFLICT)
        problem.title = "Resource Conflict"
        problem.detail = ex.message
        problem.type = URI.create("/errors/resource-conflict")
        return problem
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleBadRequest(ex: IllegalArgumentException): ProblemDetail {
        val problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST)
        problem.title = "Invalid Request"
        problem.detail = ex.message
        problem.type = URI.create("/errors/invalid-request")
        return problem
    }

}