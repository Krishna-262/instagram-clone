package com.example.instagramclone.presentation.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.instagramclone.data.local.SessionManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel (application: Application) : AndroidViewModel(application){

    private val sessionManager = SessionManager(application)

    // Sates for UI ( loading , success , error )
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val loginState : StateFlow<LoginUiState> = _uiState.asStateFlow()


    // Hardcoding the credentials
    private val validEmail = "user@example.com"
    private val validPassword = "password123"
    // defining onClick Login Button
    fun onClickLogin(email : String, password : String) {

        if(email.isBlank() || password.isBlank()){
            _uiState.value = LoginUiState.Error("Please fill in all the fields!")
            return
        }
        if(password.length < 6){
            _uiState.value = LoginUiState.Error("Password should be at least 6 characters long")
            return
        }

        // updating the ui state
        _uiState.value = LoginUiState.Loading

        viewModelScope.launch {
            // simulating the real time network delay
            delay(1500)

            if(email == validEmail && password == validPassword){
                sessionManager.saveLoginState(true)
                _uiState.value = LoginUiState.Success
            }
            else{
                _uiState.value = LoginUiState.Error("Invalid Credentials!")
            }
        }

    }

}

sealed class LoginUiState{
    data object Idle : LoginUiState()
    data object Loading : LoginUiState()
    data object Success : LoginUiState()
    data class Error(val message : String) : LoginUiState()
}