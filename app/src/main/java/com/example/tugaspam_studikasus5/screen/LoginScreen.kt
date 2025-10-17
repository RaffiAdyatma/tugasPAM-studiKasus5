package com.example.tugaspam_studikasus5.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tugaspam_studikasus5.data.UserData
import com.example.tugaspam_studikasus5.viewModel_

@Composable
fun Login(viewModel_: viewModel_, onLogin: () -> Unit, onDaftar: () -> Unit)
{
    var _nama by remember { mutableStateOf("") }
    var _pass by remember { mutableStateOf("") }

//    var _email by remember { mutableStateOf("") }
//    var _nim by remember { mutableStateOf("") }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp)
    ) {
        Text(text = "LOGIN")


        OutlinedTextField(
            value = _nama,
            onValueChange = { _nama=it },
            label = { Text("nama") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
        )

//        OutlinedTextField(
//            value = _nim,
//            onValueChange = {_nim = it},
//            label = { Text("NIM") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 10.dp)
//        )
//
//        OutlinedTextField(
//            value = _email,
//            onValueChange = { _email = it},
//            label = { Text("email") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 10.dp)
//        )

        OutlinedTextField(
            value = _pass,
            onValueChange = { _pass = it },
            label = { Text("password") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
        )

        Button (
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 10.dp),
            onClick = {
                val input: UserData = UserData(
                    nama = _nama,
//                    nim = _nim,
//                    email = _email,
                    password = _pass
                )

                if (viewModel_.login(input)){
                    onLogin()
                }
            }
        )
        {
            Text("LOGIN")
        }
        Button(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            onClick = onDaftar)
        {
            Text("DAFTAR")
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun loginPreview() {
//    Login(viewModel_ = null, onLogin = {}, onDaftar = {})
//}