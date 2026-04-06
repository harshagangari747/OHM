package com.example.onlineharekmal.model.apiconfig.DTO

data class GetProductByIdResponse (
        val message: String,
        val product: Product,
        val status: Int
    )