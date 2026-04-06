package com.example.onlineharekmal.view

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs

class SubCategoriesFragment: Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.d("TAG", "onCreate: subcategories")
        super.onCreate(savedInstanceState)
    }

    val args: SubCategoriesFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return super.onCreateView(inflater, container, savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var catId = args.categoryId
    }

}