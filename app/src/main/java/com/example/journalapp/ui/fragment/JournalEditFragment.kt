package com.example.journalapp.ui.fragment

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.HorizontalRuler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.journalapp.R
import com.example.journalapp.backend.JournalEntry
import com.example.journalapp.ui.theme.JournalAppTheme
import com.example.journalapp.ui.theme.TextStyles
import kotlinx.coroutines.flow.StateFlow
import java.time.LocalDate


@Composable
fun JournalPage(
    journal : JournalEntry? = null,
    onBack: () -> Unit,
    onDone: (JournalEntry) -> Unit
){
    val editable by rememberSaveable { mutableStateOf(journal == null) }
    var title by rememberSaveable { mutableStateOf(journal?.title ?: "") }
    var content by rememberSaveable { mutableStateOf(journal?.content ?: "") }
    val date by rememberSaveable { mutableStateOf(journal?.date ?: LocalDate.now()) }

    Scaffold(
        topBar = { JournalTopbar(
            onBack = onBack,
            onDone = {
                if(editable)
                    onDone(JournalEntry(title=title, content = content,date=date))
            }
        ) }
    ) { innerPadding->
        Image(
            painterResource(R.drawable.notebg),
            "background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize().
            padding(start=14.dp, end = 14.dp,top=4.dp, bottom = 16.dp)
        ) {
            BasicTextField(
                value = title,
                onValueChange = {title = it},
                modifier = Modifier.fillMaxWidth().weight(0.1f),
                readOnly = !editable,
                textStyle = TextStyles.subHeadingText,
                singleLine = true,
                decorationBox = {
                    Box(
                        modifier= Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart,

                        ) {
                        if(title.isEmpty() )
                            Text("Add a Title", style = TextStyles.placeholderText, fontSize = 30.sp,textDecoration = TextDecoration.Underline)

                        it()
                    }
                }
            )
            if(editable)
                HorizontalDivider(color = Color.Black, thickness = 1.dp)
            BasicTextField(
                value= content,
                onValueChange = {content = it},
                modifier = Modifier.padding(start=8.dp).fillMaxWidth(0.9f).weight(0.9f),
                readOnly = !editable,
                textStyle = TextStyles.bodyText,
                decorationBox = {
                    Box(
                        modifier= Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.TopStart,

                        ) {
                        if(title.isEmpty() )
                            Text("Write something here", style = TextStyles.placeholderText,fontSize = 16.sp)
                        it()
                    }
                }
            )
        }
    }
}
// done button, a back button
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JournalTopbar(onBack: () -> Unit, onDone: () -> Unit){
    TopAppBar(
        title= {},
        navigationIcon = {
            IconButton(onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack,"")
            }
        },
        actions = {
            IconButton(onDone) {
                Icon(Icons.Default.Check,"")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent
        )

    )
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
        JournalPage(null,{},{})
    }
}