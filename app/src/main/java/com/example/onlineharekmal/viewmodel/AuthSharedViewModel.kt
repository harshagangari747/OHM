package com.example.onlineharekmal.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.onlineharekmal.model.apiconfig.entities.Login
import com.example.onlineharekmal.model.apiconfig.entities.SignUp

class AuthSharedViewModel: ViewModel() {

    val loginData = MutableLiveData<Login>()

    val loginMessage = MutableLiveData<String>("")

    val registerMessage = MutableLiveData<String>("")

    val signUpData = MutableLiveData<SignUp>()


}