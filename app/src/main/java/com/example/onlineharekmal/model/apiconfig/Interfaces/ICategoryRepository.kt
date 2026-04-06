package com.example.onlineharekmal.model.apiconfig.Interfaces

import androidx.lifecycle.MutableLiveData
import com.example.onlineharekmal.model.apiconfig.DTO.Category

interface ICategoryRepository {

    val categoryList: MutableLiveData<List<Category>>
    val error: MutableLiveData<String>
    val isLoading: MutableLiveData<Boolean>


    fun getAllCategories()

    fun getAllSubcategories()

    fun getProductListInSubcategory()

}