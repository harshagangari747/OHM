package com.example.onlineharekmal.model.apiconfig.DTO

data class UserAddressesResponse(
    val addresses: List<Address>,
    val message: String,
    val status: Int
)