package com.example.onlineharekmal.model.apiconfig.Repositories

import androidx.lifecycle.MutableLiveData
import com.example.onlineharekmal.model.apiconfig.ApiService
import com.example.onlineharekmal.model.apiconfig.Interfaces.IUserRepository
import com.example.onlineharekmal.model.apiconfig.DTO.Address
import com.example.onlineharekmal.model.apiconfig.DTO.LoginRequest
import com.example.onlineharekmal.model.apiconfig.DTO.LoginResponse
import com.example.onlineharekmal.model.apiconfig.DTO.LogoutRequest
import com.example.onlineharekmal.model.apiconfig.DTO.NewAddressRequest
import com.example.onlineharekmal.model.apiconfig.DTO.NewUserRequest
import com.example.onlineharekmal.model.apiconfig.DTO.NewUserResponse
import com.example.onlineharekmal.model.apiconfig.DTO.UserAddressesResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class UserRepository(val apiService: ApiService): IUserRepository {

    override val showLoading = MutableLiveData<Boolean>(false)

    override val error = MutableLiveData<String>()

    override val loginResponse = MutableLiveData<LoginResponse>()

    override val registrationResponse = MutableLiveData<NewUserResponse>()

    override val isLoggedIn = MutableLiveData<Boolean>(false)

    override val addressResponse = MutableLiveData<UserAddressesResponse>()

    override fun loginUser(emailId:String, password:String) {
        val userDetails=  LoginRequest(emailId, password)
        val call = apiService.loginUser(userDetails)
        call.enqueue(object: Callback<LoginResponse>{

            override fun onResponse(
                call: Call<LoginResponse?>,
                response: Response<LoginResponse?>
            ) {
                loginResponse.postValue( response.body())
            }

            override fun onFailure(call: Call<LoginResponse?>, t: Throwable) {
                error.postValue("Can't login now")
                return

            }

        })
    }

    override fun registerUser(fullname:String, phoneNum:String, emailId: String, password: String) {
        val userRegistrationDetails = NewUserRequest(full_name = fullname, mobile_no = phoneNum, email_id = emailId, password =  password)
        val call = apiService.signUpUser(userRegistrationDetails)

        call.enqueue(object: Callback<NewUserResponse>{
            override fun onResponse(
                call: Call<NewUserResponse?>,
                response: Response<NewUserResponse?>
            ) {

                registrationResponse.postValue(response.body())

            }

            override fun onFailure(call: Call<NewUserResponse?>, t: Throwable) {
                error.postValue("Can't login now")
                return

            }
        })
    }

    override fun logoutUser(loggedInUserEmailId: String) {
        apiService.logoutUser(LogoutRequest(loggedInUserEmailId))
    }

    override fun getAddressList(loggedInUserId :Int) {
        apiService.getAllAddressesOfUser(loggedInUserId)
    }

    override fun addNewAddress(addressInfo: Address, addtype:String) {
        val newAddress = NewAddressRequest(address= addressInfo.address, title = addressInfo.title , user_id = loginResponse.value?.user?.user_id?:-1)
       apiService.addDeliveryAddress(newAddress)
    }


}