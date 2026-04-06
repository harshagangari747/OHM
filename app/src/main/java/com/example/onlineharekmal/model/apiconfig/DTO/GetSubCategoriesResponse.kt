package com.example.onlineharekmal.model.apiconfig.DTO

data class GetSubCategoriesResponse(
    val message: String,
    val status: Int,
    val subcategories: List<Subcategory>
)