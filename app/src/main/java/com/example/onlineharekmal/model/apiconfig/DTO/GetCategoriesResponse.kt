package com.example.onlineharekmal.model.apiconfig.DTO

data class GetCategoriesResponse(
    val categories: List<Category>,
    val message: String,
    val status: Int
)