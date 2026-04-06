package com.example.onlineharekmal.model.apiconfig.DTO

data class GetProductBySubCategoryResponse(
    val message: String,
    val products: List<Product>,
    val status: Int
)