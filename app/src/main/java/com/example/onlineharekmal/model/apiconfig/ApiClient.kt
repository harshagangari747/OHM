package com.example.onlineharekmal.model.apiconfig

import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient

object ApiClient {
    private val logInterceptor = HttpLoggingInterceptor().apply{
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder().addInterceptor(logInterceptor).build()

    private val shopApiClient = Retrofit.Builder()
        .baseUrl("http://103.163.198.93/myshop/index.php/")
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .build()

    val apiService = ApiClient.shopApiClient.create(ApiService::class.java)


}