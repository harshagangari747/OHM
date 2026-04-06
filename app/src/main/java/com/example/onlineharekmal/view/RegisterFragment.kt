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
import com.example.onlineharekmal.databinding.FragmentRegistrationBinding
import com.example.onlineharekmal.model.apiconfig.entities.SignUp
import com.example.onlineharekmal.viewmodel.AuthSharedViewModel


class RegisterFragment: Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.d("TAG", "onCreate: register")
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        Log.d("TAG", "onViewCreated: register")
        super.onViewCreated(view, savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = FragmentRegistrationBinding.inflate(inflater, container, false)

        val loginSharedVM =   ViewModelProvider(requireActivity())[AuthSharedViewModel::class.java]

//        binding.btnRegisterExistingUser.setOnClickListener {
//            Log.d("TAG", "onCreateView: button clicked")
////            val destination = RegisterFragmentDirections.actionFragRegistrationToFragLogin()
////            findNavController().navigate(destination)
//        }

        binding.btnRegister.setOnClickListener {

            val fullname= binding.inputRegisterFullName.text.toString()
            val mobileNum = binding.inputRegisterMobileNum.text.toString()
            val emailId = binding.inputRegisterEmailId.text.toString()
            val password = binding.inputRegisterPassword.text.toString()

            val newUser = SignUp(fullname, mobileNum, emailId, password)

            loginSharedVM.signUpData.postValue(newUser)

        }

        loginSharedVM.registerMessage.observe(viewLifecycleOwner){
            if(!it.isNullOrEmpty()){
                Toast.makeText(requireContext(),"Can't register", Toast.LENGTH_SHORT).show()
            }


        }
        return binding.root
    }
}