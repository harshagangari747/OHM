package com.example.onlineharekmal.model.apiconfig.Repositories

import androidx.lifecycle.MutableLiveData
import com.example.onlineharekmal.model.apiconfig.ApiService
import com.example.onlineharekmal.model.apiconfig.DTO.Category
import com.example.onlineharekmal.model.apiconfig.DTO.GetCategoriesResponse
import com.example.onlineharekmal.model.apiconfig.Interfaces.ICategoryRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CategoryRepository(val apiService: ApiService
): ICategoryRepository {

    override val categoryList= MutableLiveData<List<Category>>()
    override val error= MutableLiveData<String>()
    override val isLoading= MutableLiveData<Boolean>(false)


    override fun getAllCategories() {
        val call = apiService.getCategories()
        call.enqueue(object : Callback<GetCategoriesResponse>{

            override fun onResponse(
                call: Call<GetCategoriesResponse?>,
                response: Response<GetCategoriesResponse?>
            ) {
                categoryList.postValue(response.body()?.categories)
            }

            override fun onFailure(call: Call<GetCategoriesResponse?>, t: Throwable) {
                error.postValue(t.message)
            }

        })
    }

    override fun getAllSubcategories() {
        TODO("Not yet implemented")
    }

    override fun getProductListInSubcategory() {
        TODO("Not yet implemented")
    }
}