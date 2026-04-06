package com.example.onlineharekmal.model.apiconfig.DTO

data class NewUserRequest(
    val email_id: String,
    val full_name: String,
    val mobile_no: String,
    val password: String
)