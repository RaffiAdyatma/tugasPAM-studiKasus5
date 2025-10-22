package com.example.tugaspam_studikasus5

import androidx.lifecycle.ViewModel
import com.example.tugaspam_studikasus5.data.UserData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class viewModel_: ViewModel() {

    private val _user = MutableStateFlow(UserData())
    val user: StateFlow<UserData> = _user



    fun daftar(daftar: UserData){
        user.value.nama = daftar.nama
        user.value.nim = daftar.nim
        user.value.email = daftar.email
        user.value.password = daftar.password
    }

    fun login(input: UserData): Boolean{

        return input.nama.uppercase()==user.value.nama.uppercase() && input.password==user.value.password

    }
}