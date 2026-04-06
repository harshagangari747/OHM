package com.example.onlineharekmal.view

import androidx.recyclerview.widget.RecyclerView
import com.example.onlineharekmal.databinding.ViewHolderCategoriesBinding
import com.example.onlineharekmal.model.apiconfig.DTO.Category

class CategoriesViewHolder(
    val binding: ViewHolderCategoriesBinding,
): RecyclerView.ViewHolder(binding.root) {

    fun bind(category: Category, onCategoryClickListener: (Int) -> Unit){
        binding.displayCategoryName.text = category.category_name

        binding.imgCategoryLogo.setOnClickListener {  onCategoryClickListener(category.category_id.toInt())}
    }

}