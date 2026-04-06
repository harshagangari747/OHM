package com.example.onlineharekmal.model.apiconfig.DTO

data class LoginResponse(
    val message: String,
    val status: Int,
    val user: User
)