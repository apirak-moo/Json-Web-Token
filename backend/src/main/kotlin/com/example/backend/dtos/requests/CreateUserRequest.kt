package com.example.backend.dtos.requests

import com.example.backend.models.Role
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import org.jetbrains.annotations.NotNull

data class CreateUserRequest(

    @field:NotBlank(message = "กรุณากรอกอีเมล")
    @field:Email(message = "รูปแบบอีเมลไม่ถูกต้อง")
    val email: String,

    @field:NotBlank(message = "กรุณากรอกรหัสผ่าน")
    @field:Size(min = 8, max = 20, message = "รหัสผ่านต้องมี 8-20 ตัวอักษร")
    @field:Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@\$!%*?&]).{8,20}$",
        message = "รหัสผ่านต้องมีตัวพิมพ์ใหญ่, ตัวพิมพ์เล็ก, ตัวเลข, และสัญลักษณ์"
    )
    val password: String,

    @field:NotNull("กรุณาเลือก role ที่ถูกต้อง")
    val role: Role

)
