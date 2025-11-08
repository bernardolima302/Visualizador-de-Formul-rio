package com.example.visualizadorformulario

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    val nome = MutableLiveData<String>()
    val email = MutableLiveData<String>()
    val telefone = MutableLiveData<String>()
}