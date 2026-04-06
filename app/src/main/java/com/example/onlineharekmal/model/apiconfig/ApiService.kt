package com.example.onlineharekmal.model.apiconfig

import okhttp3.Address
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query
import com.example.onlineharekmal.model.apiconfig.DTO.*;

interface ApiService {

    //===========================User api endpoints

    @POST("User/register")
    fun signUpUser(@Body newUserRequest: NewUserRequest): Call<NewUserResponse>


    @POST("User/auth")
    fun loginUser(@Body userDetails: LoginRequest): Call<LoginResponse>

    @POST("User/logout")
    fun logoutUser(@Body logoutRequest: LogoutRequest): Call<LogoutRequest>

    @POST("User/address")
    fun addDeliveryAddress(
        @Body address: NewAddressRequest
    ): Call<NewAddressResponse>


    @GET("User/addresses/{user_id}")
    fun getAllAddressesOfUser(
        @Path("user_id") user_id: Int
    ): Call<List<Address>>


    //===========================Category enpdoints

    @GET("Category")
    fun getCategories(): Call<GetCategoriesResponse>


    @GET("SubCategory")
    fun getSubCategories(
        @Query("category_id") categoryId: Int
    ): Call<GetSubCategoriesResponse>

    @GET("SubCategory/products/{sub_category_id}")
    fun getProductsInaSubCategory(
        @Path("sub_category_id") sub_category_id: Int

    ): Call<GetProductBySubCategoryResponse>

    //===========================Product endpoints

    @GET("Product/search")
    fun searchForAProduct(
        @Query("query") search_text: String
    ): Call<GetProductBySearchResponse>


    @GET("Product/details/{product_id}")
    fun getProductById(@Path("product_id") product_id: Int): Call<GetProductByIdResponse>

    //===========================Order endpoints

    @POST("Order")
    fun makeOrder(
        @Body newOrder: NewOrderRequest
    ): Call<NewOrderResponse>

    @GET("Order/userOrders/{user_id}")
    fun getAllOrdersOfUser(@Path("user_id") userId: Int): Call<GetUserOrdersResponse>

    @GET("Order")
    fun getOrderById(@Query("order_id") orderId: Int): Call<GetOrderSummaryResponse>

}




