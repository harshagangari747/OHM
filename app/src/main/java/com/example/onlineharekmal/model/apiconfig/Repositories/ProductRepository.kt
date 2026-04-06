package com.example.onlineharekmal.model.apiconfig.Repositories

import com.example.onlineharekmal.model.apiconfig.ApiService
import com.example.onlineharekmal.model.apiconfig.Interfaces.IProductRepository

class ProductRepository(val apiService: ApiService): IProductRepository {
    override fun getProductListBySearch() {
        TODO("Not yet implemented")
    }

    override fun getProductById() {
        TODO("Not yet implemented")
    }


}