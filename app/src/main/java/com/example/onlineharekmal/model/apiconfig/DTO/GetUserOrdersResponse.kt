package com.example.onlineharekmal.model.apiconfig.DTO

data class GetUserOrdersResponse(
    val message: String,
    val orders: List<Order>,
    val status: Int
)