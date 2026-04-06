package com.example.onlineharekmal.view

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.onlineharekmal.databinding.FragmentCategoriesBinding
import com.example.onlineharekmal.model.apiconfig.ApiClient
import com.example.onlineharekmal.model.apiconfig.DTO.Category
import com.example.onlineharekmal.model.apiconfig.Repositories.CategoryRepository
import com.example.onlineharekmal.viewmodel.CategoryViewModel

class CategoriesFragment: Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.d("TAG", "onCreate: categories")
        super.onCreate(savedInstanceState)
    }
    lateinit var binding: FragmentCategoriesBinding

    lateinit var categoryViewModel : CategoryViewModel



    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCategoriesBinding.inflate(inflater, container, false)
        categoryViewModel = CategoryViewModel(CategoryRepository(ApiClient.apiService))

        categoryViewModel.getAllCategories()




        setupObservers()



        return binding.root
    }

    fun setupObservers(){

        categoryViewModel.categoryList.observe(viewLifecycleOwner){
            categories->
                binding.rvCategories.adapter = CategoriesAdapter(categories){
                    categoryId->
                    val directions = CategoriesFragmentDirections.actionFragCategoryToFragSubCategoryProducts(categoryId)
                    findNavController().navigate(directions)
                }
                binding.rvCategories.layoutManager = GridLayoutManager(requireContext(),2)
        }



    }

    fun setUpEventListeners(){




    }

}