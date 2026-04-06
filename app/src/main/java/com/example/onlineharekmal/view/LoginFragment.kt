package com.example.onlineharekmal.view

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.onlineharekmal.R
import com.example.onlineharekmal.databinding.FragmentLoginBinding
import com.example.onlineharekmal.model.apiconfig.ApiClient
import com.example.onlineharekmal.model.apiconfig.Repositories.UserRepository
import com.example.onlineharekmal.model.apiconfig.entities.Login
import com.example.onlineharekmal.viewmodel.AuthSharedViewModel
import com.example.onlineharekmal.viewmodel.UserLoginViewModel

class LoginFragment: Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = FragmentLoginBinding.inflate(inflater, container, false)

        val loginSharedVM =   ViewModelProvider(requireActivity())[AuthSharedViewModel::class.java]

//        binding.btnLoginNoAccount.setOnClickListener {
//
//            val destination = LoginFragmentDirections.actionFragLoginToFragRegistration()
//            Log.d("NavCheck", "Current destination BEFORE: ${findNavController().currentDestination?.label}")
//            findNavController().navigate(destination)
//            Log.d("NavCheck", "Current destination AFTER: ${findNavController().currentDestination?.label}")
//
////            val registerFragment = RegisterFragment()
////            parentFragmentManager.beginTransaction().add(R.id.registration_fragment, registerFragment).addToBackStack("registrationfrag").commit()
//        }

        binding.btnLoginNoAccount.setOnClickListener {
            val navController = findNavController()

            if (navController.currentDestination?.id == R.id.fragment_login) {
                val destination = LoginFragmentDirections.actionFragLoginToFragRegistration()
                navController.navigate(destination)
            }
        }

        binding.btnLogin.setOnClickListener {

            val emailId = binding.inputLoginEmailId.text.toString()
            val password = binding.inputLoginPassword.text.toString()
            loginSharedVM.loginData.postValue(Login(emailId, password))

        }

        loginSharedVM.loginMessage.observe(viewLifecycleOwner){
            if(!it.isNullOrEmpty()){
                Toast.makeText(requireContext(),"Can't login", Toast.LENGTH_SHORT).show()
            }


        }

        return binding.root

    }
}