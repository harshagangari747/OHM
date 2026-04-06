package com.example.onlineharekmal.model.apiconfig.DTO

data class GetProductBySearchResponse(
    val message: String,
    val product: List<Product>,
    val status: Int
)