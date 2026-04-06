package com.example.onlineharekmal.model.apiconfig.Interfaces

import androidx.lifecycle.MutableLiveData
import com.example.onlineharekmal.model.apiconfig.DTO.Address
import com.example.onlineharekmal.model.apiconfig.DTO.LoginRequest
import com.example.onlineharekmal.model.apiconfig.DTO.LoginResponse
import com.example.onlineharekmal.model.apiconfig.DTO.NewUserRequest
import com.example.onlineharekmal.model.apiconfig.DTO.NewUserResponse
import com.example.onlineharekmal.model.apiconfig.DTO.UserAddressesResponse

interface IUserRepository {
    val showLoading: MutableLiveData<Boolean>

    val error : MutableLiveData<String>

    val loginResponse : MutableLiveData<LoginResponse>

    val registrationResponse : MutableLiveData<NewUserResponse>

    val isLoggedIn : MutableLiveData<Boolean>

    val addressResponse : MutableLiveData<UserAddressesResponse>
    fun loginUser(emailId: String, password:String)

    fun registerUser(fullname:String, phoneNum:String, emailId: String, password: String)

    fun logoutUser(emailId: String)

    fun getAddressList(userId: Int)


    fun addNewAddress(addressInfo: Address, title:String)

}