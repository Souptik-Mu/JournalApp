package com.example.journalapp.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.journalapp.ui.theme.JournalAppTheme
import com.example.journalapp.ui.theme.TextStyles.inputFieldText
import com.example.journalapp.ui.theme.TextStyles.placeholderText
import com.example.journalapp.R


@Composable
fun PasswordField(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    placeholder: String? = null
){
    //todo later: Animated reveal of text
    var visible by remember { mutableStateOf(false) }
    Box(modifier = Modifier
        .fillMaxWidth()
        .background(Color(0x00FFFFFF), RoundedCornerShape(8.dp))
        .border(1.dp, Color(0x80000000), RoundedCornerShape(8.dp))
    ) {
        Row(
            modifier = Modifier.padding(0.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {

            Icon(
                Icons.Default.Lock,
                contentDescription = null,
                modifier = Modifier.size(28.dp).padding(start= 8.dp)
            )
            BasicSecureTextField(
                state = state,
                textStyle = inputFieldText,
                textObfuscationMode =
                    if (visible) TextObfuscationMode.Visible
                    else TextObfuscationMode.Hidden,
                decorator = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (state.text.isEmpty() && !placeholder.isNullOrEmpty()) {
                            Text(
                                text = placeholder,
                                style = placeholderText
                            )
                        }
                        it()
                    }
                },
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = {visible = !visible},
            ) {
                Icon(
                    if(visible)
                        painterResource(R.drawable.outline_password_2_off_24)
                    else
                        painterResource(R.drawable.outline_password_2_24),
                    "PasswordShow",
                    modifier = Modifier.fillMaxSize(0.5f)
                )
            }
            //eye icon to control visibility
        }
    }
}

@Preview(name = "Light Mode",showBackground = true)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable
fun SplashPreview(){
    JournalAppTheme {

    }
}