package com.example.a2e

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a2e.ui.theme.A2eTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navCon = rememberNavController()
            val viewModel = remember { ViewModeel() }
            A2eTheme {
                Scaffold(bottomBar = {

                    BottomAppBar {
                        Row {
                            TextButton(
                                onClick = { navCon.navigate("Attractions") }) {
                                Text(
                                    "Attractions",
                                    color = if (navCon.currentDestination?.route == "Attractions") Color.Red else Color.Black
                                )
                            }
                            TextButton(
                                onClick = { navCon.navigate("Home") }) {
                                Text(
                                    "Logo",
                                    color = if (navCon.currentDestination?.route == "Main") Color.Red else Color.Black
                                )
                            }
                            TextButton(
                                onClick = { navCon.navigate("Profile") }) {
                                Text(
                                    "Profile",
                                    color = if (navCon.currentDestination?.route == "Profile") Color.Red else Color.Black
                                )
                            }

                        }
                    }
                }) { innerPad: PaddingValues ->

                    NavHost(
                        navController = navCon, startDestination = "Home"
                    ) {
                        composable(
                            route = "Home",
                        ) {
                            MainScreen(
                                InnerPad = innerPad, model = viewModel, navController = navCon
                            )
                        }
                        composable(
                            route = "Attractions",
                        ) {
                            Attractions(
                                InnerPad = innerPad, model = viewModel, navController = navCon
                            )
                        }
                        composable(
                            route = "Profile",
                        ) {

                            ProfileNav(
                                account = viewModel.profile,
                                InnerPad = innerPad, model = viewModel, navController = navCon)


                        }
                        composable(
                            route = "Message",
                        ) {
                            MessagePage(
                                InnerPad = innerPad, model = viewModel, navController = navCon,
                                messageList = viewModel.messages
                            )
                        }

                    }
                }

            }
        }
    }
}


class ViewModeel() : ViewModel() {
    val trips = listOf<Trip>(
        Trip(),
        Trip(image = R.drawable.ic_launcher_foreground),
        Trip(),
        Trip(),
        Trip(),
        Trip(),
        Trip(),
        Trip(),
    )
    var profile: Account? by mutableStateOf<Account?>(null)
    fun findTrip(title: String): Trip? {
        return trips.find { it.title.contains(title, ignoreCase = true) }
    }

    var messages = mutableListOf(
        MessageItem(),
        MessageItem(),
        MessageItem(),
        MessageItem(),
        MessageItem(),
        MessageItem(),
    )


}

data class Account(
    val name: String, val password: String, val mail: String
)

data class Trip(
    val image: Int = R.drawable.ic_launcher_background,
    val favorites: Int = 103,
    val title: String = "example Trip",
    val Username: String = "Public username"
)

