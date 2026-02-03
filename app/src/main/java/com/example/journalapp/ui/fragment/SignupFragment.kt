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
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.journalapp.R
import com.example.journalapp.backend.data.repository.AuthMan
import com.example.journalapp.backend.AuthResult
import com.example.journalapp.backend.LiveScreen
import com.example.journalapp.ui.components.PasswordField
import com.example.journalapp.ui.components.SunsetButton
import com.example.journalapp.ui.components.TextBox
import com.example.journalapp.ui.theme.JournalAppTheme
import com.example.journalapp.ui.theme.TextStyles
import com.example.journalapp.ui.viewModels.AuthVM

@Composable
fun SignupFragment(onSignupSuccess: () -> Unit,vm: AuthVM = hiltViewModel()){

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    val passwState = remember {TextFieldState("")}
    val passwStateC = remember {TextFieldState("")}
    var errorText by remember { mutableStateOf("") }

    val signupState by vm.loginState.collectAsState()

    LaunchedEffect(signupState) {
        if (signupState is AuthResult.Success) {
            onSignupSuccess()
            vm.consumeState()
        }
    }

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
            Text("Sign Up", style = TextStyles.headingText)
            Spacer(Modifier.height(60.dp))
            Column(
                modifier = Modifier.padding(6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextBox(
                    name,
                    onValueChange = {name = it},
                    placeholderText= "Enter name",
                    icon = Icons.Default.Person
                )
                TextBox(
                    email,
                    onValueChange = {email = it},
                    placeholderText= "Enter mail",
                    icon = Icons.Default.MailOutline
                )
                PasswordField(
                    state = passwState,
                    placeholder = "Password",
                )
                PasswordField(
                    state = passwStateC,
                    placeholder = "Conform Password",
                )

                if (signupState is AuthResult.Error)
                    Text(
                        (signupState as AuthResult.Error).msg
                        , style = TextStyles.errorText
                    )

                Spacer(Modifier.height(20.dp))
                SunsetButton(
                    {
                        if(passwState.text != passwStateC.text)
                            return@SunsetButton
                        vm.signUp(name, passwState.text.toString())
                    },
                    "Register"
                )
            }
        }
    }
}

@Preview(name = "Light Mode",showBackground = true, showSystemUi = true,
    uiMode = Configuration.UI_MODE_TYPE_NORMAL
)
@Preview(
    uiMode = Configuration.UI_MODE_TYPE_NORMAL,
    showBackground = true,
    name = "Dark Mode"
)
@Composable
fun SignupPreview(){
    JournalAppTheme {
        SignupFragment({})
    }
}