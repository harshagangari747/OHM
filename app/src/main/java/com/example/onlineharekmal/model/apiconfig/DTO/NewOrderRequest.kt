package com.example.onlineharekmal.model.apiconfig.DTO

data class NewOrderRequest(
    val bill_amount: Int,
    val delivery_address: DeliveryAddress,
    val items: List<Item>,
    val payment_method: String,
    val user_id: Int
)