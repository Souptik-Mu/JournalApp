package com.example.journalapp.ui.fragment

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.journalapp.R
import com.example.journalapp.backend.AuthMan
import com.example.journalapp.backend.AuthResult
import com.example.journalapp.backend.LiveScreen
import com.example.journalapp.ui.components.PasswordField
import com.example.journalapp.ui.components.SunsetButton
import com.example.journalapp.ui.components.TextBox
import com.example.journalapp.ui.theme.JournalAppTheme
import com.example.journalapp.ui.theme.TextStyles


@Composable
fun LoginFragment(navigator: NavHostController = rememberNavController()){
    //login
    //please login to acc
    //name
    //pass
    //remember me
    //login (buttn)
    // Don;t have acc register
    var name by remember { mutableStateOf("") }
    val passwState = remember {TextFieldState("")}
    var errorText by remember { mutableStateOf("") }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.CenterStart
    ) {
        Image(painterResource(R.drawable.backg0),
            "",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        Column(
            modifier = Modifier.padding( 20.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Login", style = TextStyles.headingText)
            Spacer(Modifier.height(60.dp))
            Column(
                modifier = Modifier.padding(6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                TextBox(
                    name,
                    onValueChange = {name = it},
                    placeholderText= "Enter name",
                    icon = Icons.Default.Person
                )
                PasswordField(
                    state = passwState,
                    placeholder = "Password",
                )

                if(!errorText.isEmpty())
                    Text(errorText, style = TextStyles.errorText)

                Spacer(Modifier.height(20.dp))
                SunsetButton(
                    {
                        when(val result = AuthMan.login(name,passwState.toString())){
                            is AuthResult.Error -> {
                                errorText = "Auth Error! " + result.msg
                                navigator.navigate("journal")
                            }
                            is AuthResult.Success -> {
                                navigator.navigate(LiveScreen.Home.route)
                            }
                        }
                    },
                    "Login"
                )
                //DreamyButton({})
            }
        }

    }

}

fun handleLoginButton(){
    //AuthMan.login()
}



@Preview(name = "Light Mode",showBackground = true,showSystemUi = true)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode",
    //device= "id:pixel_4",//10.1in,
            showSystemUi = true,
)
@Composable
fun LoginPreview(){
    JournalAppTheme {
        LoginFragment()
    }
}




/*
on login button click
when (val result = AuthManager.login(username, password)) {
                is AuthResult.Success -> {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }

                is AuthResult.Error -> {
                    error = result.message
                }
            }


            */