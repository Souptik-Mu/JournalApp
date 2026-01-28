package com.example.journalapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import dagger.hilt.android.AndroidEntryPoint
import com.example.journalapp.backend.JournalListVM
import com.example.journalapp.backend.LiveScreen
import com.example.journalapp.ui.fragment.HomePage
import com.example.journalapp.ui.fragment.JournalPage
import com.example.journalapp.ui.fragment.LoginFragment
import com.example.journalapp.ui.fragment.SignupFragment
import com.example.journalapp.ui.fragment.WelcomeFragment
import com.example.journalapp.ui.theme.JournalAppTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JournalAppTheme {
                JournalAppApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun JournalAppApp() {
    val navCtrl = rememberNavController()

    NavHost(
        navCtrl,
        LiveScreen.Welcome.route
    ) {
        composable(LiveScreen.Welcome.route) {
            WelcomeFragment(
                onLogin= {
                    navCtrl.navigate(LiveScreen.Login.route)
                },
                onSignup= {
                    navCtrl.navigate(LiveScreen.Signup.route)
                }
            )
        }
        composable(LiveScreen.Login.route) {
            LoginFragment(
                onLoginSuccess= {
                    navCtrl.navigate(LiveScreen.Home.route) {
                        popUpTo(LiveScreen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
        composable(LiveScreen.Signup.route) {
            SignupFragment(
                onSignupSuccess= {
                    navCtrl.navigate(LiveScreen.Home.route){
                        popUpTo(LiveScreen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }

        navigation(startDestination = LiveScreen.Home.route, route = "Home_graph") {
            composable(LiveScreen.Home.route) {
                val vm: JournalListVM = hiltViewModel()
                HomePage(vm)
                //JournalListVM(JournalRepo())
            }
            composable(LiveScreen.Profile.route) { }
            composable("journal") {
                val viewModel: JournalListVM = viewModel()
                JournalPage(viewModel)
            }
            /*
            composable(
                route = "${LiveScreen.Editor.route}/{journalId}",
                arguments = listOf(
                    navArgument("journalId") {
                        type = NavType.LongType
                        defaultValue = -1
                    }
                )
            ) {
                JournalEditorScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            * */
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JournalAppTheme {
        JournalAppApp()
    }
}