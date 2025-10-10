package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.screen.*

data class UserData(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val alamat: String = ""
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCv2App()
        }
    }
}

@Composable
fun MyCv2App() {
    val navController = rememberNavController()
    var userData by remember { mutableStateOf(UserData()) }

    NavHost(navController = navController, startDestination = "login") {

        composable("login") {
            LoginScreen(
                onLogin = {
                    navController.navigate("detail")
                },
                onDaftar = {
                    navController.navigate("daftar")
                }
            )
        }

        composable("daftar") {
            DaftarScreen(
                onSimpan = { nim, nama, email, alamat ->
                    userData = UserData(nim, nama, email, alamat)
                    navController.navigate("detail")
                }
            )
        }

        composable("detail") {
            DetailScreen(
                userData = userData,
                onDaftarBaru = { navController.navigate("daftar") }
            )
        }
    }
}
