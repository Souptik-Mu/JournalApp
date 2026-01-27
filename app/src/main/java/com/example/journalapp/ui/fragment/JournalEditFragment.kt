package com.example.journalapp.ui.fragment

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.journalapp.backend.JournalListVM
import com.example.journalapp.ui.theme.JournalAppTheme



@Composable
fun JournalPage(viewModel: JournalListVM){

}

@Preview(name = "Light Mode",showBackground = true,showSystemUi = true)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode",
    showSystemUi = true,
)
@Composable
fun JournalPreview(){
    JournalAppTheme {
        LoginFragment()
    }
}