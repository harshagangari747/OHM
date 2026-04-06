package com.example.onlineharekmal.viewmodel

import androidx.lifecycle.ViewModel
import com.example.onlineharekmal.model.apiconfig.DTO.Category
import com.example.onlineharekmal.model.apiconfig.Interfaces.ICategoryRepository

class CategoryViewModel(val categoryRepo: ICategoryRepository): ViewModel() {
    val categoryList = categoryRepo.categoryList
    val message = categoryRepo.error

    fun getAllCategories(){
        categoryRepo.getAllCategories()
    }
}