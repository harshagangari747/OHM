package com.example.onlineharekmal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.onlineharekmal.model.apiconfig.Interfaces.IUserRepository
import com.example.onlineharekmal.model.apiconfig.DTO.LoginRequest
import com.example.onlineharekmal.model.apiconfig.DTO.NewUserRequest
import com.example.onlineharekmal.model.apiconfig.Repositories.UserRepository
import com.example.onlineharekmal.model.apiconfig.entities.Login

class UserLoginViewModel(val userRepo : IUserRepository): ViewModel() {
    var loginInfo = userRepo.loginResponse
    var signUpInfo =  userRepo.registrationResponse

    var error = userRepo.error
    var isLoading = userRepo.showLoading

    val loginSharedVM = AuthSharedViewModel()


    fun loginUser(emailId:String, password:String){
        var result =  userRepo.loginUser(emailId, password)

    }

    fun registerUser(fullname:String, phoneNum:String, emailId: String, password: String){
        var result = userRepo.registerUser(fullname, phoneNum, emailId, password)
    }







}

class UserVMFactory(val userRepo : IUserRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return UserLoginViewModel(userRepo) as T
    }
}