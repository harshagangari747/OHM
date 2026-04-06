package com.example.onlineharekmal.model.apiconfig.Repositories

import com.example.onlineharekmal.model.apiconfig.ApiService
import com.example.onlineharekmal.model.apiconfig.Interfaces.IOrderRepository

class OrderRepository(val apiService: ApiService): IOrderRepository {
    override fun placeOrder() {
        TODO("Not yet implemented")
    }

    override fun getOrderById() {
        TODO("Not yet implemented")
    }

    override fun getOrdersList() {
        TODO("Not yet implemented")
    }
}