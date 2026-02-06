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
import com.example.journalapp.ui.viewModels.JournalListVM
import com.example.journalapp.backend.LiveScreen
import com.example.journalapp.ui.fragment.HomePage
import com.example.journalapp.ui.fragment.JournalPage
import com.example.journalapp.ui.fragment.LoginFragment
import com.example.journalapp.ui.fragment.SignupFragment
import com.example.journalapp.ui.fragment.WelcomeFragment
import com.example.journalapp.ui.theme.JournalAppTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.example.journalapp.backend.SessionMan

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
            composable(LiveScreen.Home.route) { entry->
                val parentEntry = remember(entry) {
                    navCtrl.getBackStackEntry("Home_graph")
                }
                val vm: JournalListVM = hiltViewModel(parentEntry)
                val journalList by vm.journalList.collectAsState()

                HomePage(
                    journalList,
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
                val parentEntry = remember(it) {
                    navCtrl.getBackStackEntry("Home_graph")
                }
                val vm: JournalListVM = hiltViewModel(parentEntry)

                val id = it.arguments?.getLong("j_Id") ?: -1
                val journal = if(id == -1L) null else vm.journalList.collectAsState().value.find { it.id == id }

                JournalPage(
                    journal = journal,
                    onBack = { navCtrl.popBackStack() },
                    onDone = {title,content->
                        if(journal==null)
                            vm.addEntry(title,content)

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