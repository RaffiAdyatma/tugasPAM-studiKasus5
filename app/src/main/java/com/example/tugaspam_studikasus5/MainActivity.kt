package com.example.tugaspam_studikasus5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tugaspam_studikasus5.screen.Login
import com.example.tugaspam_studikasus5.screen.daftar
import com.example.tugaspam_studikasus5.screen.detail
import com.example.tugaspam_studikasus5.ui.theme.MyCV2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                val navController = rememberNavController()
                val viewModel_: viewModel_ = viewModel()

                NavHost(navController = navController, startDestination= Navigation.LOGIN){
                    composable(Navigation.LOGIN) {
                        Login(
                            viewModel_,
                            onDaftar = {navController.navigate(Navigation.DAFTAR)},
                            onLogin = {navController.navigate(Navigation.DETAIL)})
                    }
                    composable(Navigation.DAFTAR) {
                        daftar(onSimpan = {
                            viewModel_.daftar(it)
                            navController.navigate(Navigation.DETAIL)
                        })
                    }
                    composable(Navigation.DETAIL) {
                        detail(viewModel_.user.collectAsState().value, onDaftar = {navController.navigate(Navigation.DAFTAR)})
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyCV2Theme {
        Greeting("Android")
    }
}