package com.example.onlineharekmal.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.onlineharekmal.databinding.ViewHolderCategoriesBinding
import com.example.onlineharekmal.model.apiconfig.DTO.Category

class CategoriesAdapter(
    val categories: List<Category>,
    val onCategoryClick: (Int)->Unit


): RecyclerView.Adapter<CategoriesViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoriesViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ViewHolderCategoriesBinding.inflate(inflater, parent, false)
        return CategoriesViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CategoriesViewHolder,
        position: Int
    ) {
        holder.bind(categories[position], onCategoryClick)
    }

    override fun getItemCount(): Int = categories.size
}