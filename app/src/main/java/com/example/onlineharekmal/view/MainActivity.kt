package com.example.onlineharekmal.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.onlineharekmal.R
import com.example.onlineharekmal.databinding.ActivityMainBinding
import com.example.onlineharekmal.databinding.FragmentLoginBinding
import com.example.onlineharekmal.model.apiconfig.ApiClient
import com.example.onlineharekmal.model.apiconfig.Repositories.UserRepository
import com.example.onlineharekmal.viewmodel.AuthSharedViewModel
import com.example.onlineharekmal.viewmodel.UserLoginViewModel
import okhttp3.Interceptor

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    val userViewModel = UserLoginViewModel(UserRepository(ApiClient.apiService))

    lateinit var loginSharedVM : AuthSharedViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()



        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUpObservers()
        setUpEventListeners()

        val loginFragment = LoginFragment()

        supportFragmentManager.beginTransaction()
            .add(R.id.nav_host_fragment_container, loginFragment)
            .addToBackStack("loginfrag")
            .commit()

    }

    fun setUpObservers(){

        loginSharedVM  = ViewModelProvider(this)[AuthSharedViewModel::class.java]

        loginSharedVM.loginData.observe(this){
                loginInfo->

            userViewModel.loginUser(loginInfo.email, loginInfo.password)
        }

        userViewModel.loginInfo.observe(this){
            if(it.status!=0){
                loginSharedVM.loginMessage.postValue("Can't login")
            }else{
                supportFragmentManager.beginTransaction()
                    .add(R.id.fragment_category, CategoriesFragment())
                    .addToBackStack("categoryfrag")
                    .commit()
            }
        }

        loginSharedVM.signUpData.observe(this){
                signUpInfo->

            userViewModel.registerUser(signUpInfo.fullname, signUpInfo.password, signUpInfo.emailId, signUpInfo.password)
        }


        userViewModel.signUpInfo.observe(this){
            if(it.status!=0){
                loginSharedVM.registerMessage.postValue("Can't register at this time")
            }
            else{

            }
        }

    }

    fun setUpEventListeners(){



    }
}