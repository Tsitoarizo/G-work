package com.example.g_work.data.model

data class User(
    val id: Long,
    val name: String,
    val email: String,
    val roles: List<String>? = null
)

data class LoginResponse(
    val access_token: String,
    val token_type: String,
    val user: User
)

data class Attendance(
    val id: Long,
    val date: String,
    val check_in: String?,
    val check_out: String?,
    val status: String
)

data class Leave(
    val id: Long,
    val type: String,
    val start_date: String,
    val end_date: String,
    val status: String, // pending, approved, rejected
    val reason: String?
)
