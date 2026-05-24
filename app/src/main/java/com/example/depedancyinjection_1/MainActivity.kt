package com.example.depedancyinjection_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.depedancyinjection_1.ui.theme.DepedancyInjection_1Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DepedancyInjection_1Theme {
                NavComponent()
            }
        }
    }
}

@Composable
fun NavComponent(){

    val navController = rememberNavController() // to define the state of the navigation

    NavHost(navController = navController, startDestination = "Screen1")
    {
        composable("Screen1") {
            UserUI(navController = navController)
        }


        composable("Screen2") {
            UsersDirectory(navController = navController)
        }





//        composable("Screen2/{postId}") { backStackEntry ->
//            val postId = backStackEntry.arguments?.getString("postId")?.toIntOrNull() ?: 1
//            Discussion_UI(navController = navController, postId = postId)
//        }
//
//        composable("Screen3/{name}"){ backStackEntry ->
//            val name = backStackEntry.arguments?.getString("name")?.toString() ?: ""
//            Profile(navController = navController, name = name)
//        }

    }
}
