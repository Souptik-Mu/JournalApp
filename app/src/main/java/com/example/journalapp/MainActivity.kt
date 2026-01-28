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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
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
import androidx.compose.runtime.collectAsState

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
                HomePage(
                    vm,
                    onAdd = { navCtrl.navigate(LiveScreen.Journal.route) },
                    onCardClicked = { id->
                        navCtrl.navigate("${LiveScreen.Journal.route}?journalId=${id}")
                        // here in route ?key=value defines optional argument
                    }
                )
            }
            composable(
                route = "${LiveScreen.Journal.route}?journalId={j_Id}",
                arguments = listOf(
                    navArgument("j_Id") {
                        type = NavType.LongType
                        defaultValue = -1
                    }
                )
            ) {
                val vm: JournalListVM = hiltViewModel()

                val id = it.arguments?.getLong("j_Id") ?: -1
                val journal = if(id == -1L) null else vm.journalList.collectAsState().value.find { it.id == id }

                JournalPage(
                    journal = journal,
                    onBack = { navCtrl.popBackStack() },
                    onDone = {entry->
                        if(journal==null)
                            vm.addEntry(entry) //TODO : This not working (probably)

                        navCtrl.popBackStack()
                    }
                )
            }
            composable(LiveScreen.Profile.route) { }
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