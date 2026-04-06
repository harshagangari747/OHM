package com.example.onlineharekmal.model.apiconfig.DTO

data class GetOrderSummaryResponse(
    val message: String,
    val order: Order,
    val status: Int
)