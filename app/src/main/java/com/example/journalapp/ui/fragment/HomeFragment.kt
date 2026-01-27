package com.example.journalapp.ui.fragment

import android.content.res.Configuration
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.journalapp.R
import com.example.journalapp.backend.JournalEntry
import com.example.journalapp.backend.JournalListVM
import com.example.journalapp.ui.components.JournalCard
import com.example.journalapp.ui.theme.JournalAppTheme
import com.example.journalapp.ui.theme.TextStyles
import java.time.LocalDate


@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun HomePage(vm : JournalListVM ){
    val journalList by vm.journalList.collectAsState()
   HomeBody(journalList)
}


@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun HomeBody(journalList :List<JournalEntry>){
    Scaffold(
        topBar = { Topbar() },
        floatingActionButton = { FAB({/* navigate to journal edit page*/}) }
    ) { innerPadding->

        Image(painterResource(R.drawable.backg6),
            "HomeBackground",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(10.dp)
        ) {

            Text("My Journal", style = TextStyles.headingText)

            LazyColumn(modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.8f)
                ,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items=journalList,key= {it.id}){ item ->
                    JournalCard(item,{})
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Topbar(){
    TopAppBar(
        title = {
        },
        navigationIcon = {
            IconButton(onClick = {}) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer)
                    ,
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search entries"
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Calendar view"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = Color.Transparent
        )
        
    )
}
@Composable
fun FAB(onClick: ()->Unit){
    FloatingActionButton(onClick,
        shape = CircleShape,
        containerColor = Color(0xFFf39281),
        contentColor = Color.White,//(0xFFf39281)
        elevation = FloatingActionButtonDefaults.elevation(4.dp),
        content = {
            Icon(
                Icons.Default.Add,
                contentDescription = "Add new entry",
                modifier = Modifier.size(42.dp),
                tint = Color.White
            )
        }
    )
}


@RequiresApi(Build.VERSION_CODES.S)
@Preview(name = "Light Mode",showBackground = true,showSystemUi = true)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode",
    showSystemUi = true
)
@Composable
fun HomePreview(){
    JournalAppTheme {
        val jl :List<JournalEntry> = listOf(
            JournalEntry(
                id = 1L,
                title = "Test Entry",
                content = "This is a test journal entry.",
                date = LocalDate.of(2025, 12, 27)
            ),
            JournalEntry(2L,
                "Thoughts on the Future",
                "Feeling a bit reflective. Lots of" +
                        " decisions to make about my " +
                        "career path " + "and how to not defenestrate myself.",
                LocalDate.of(2026, 1, 24)
            ),
            JournalEntry(
                id = 3L,
                title = "What to do",
                content = "To Be or Not To bEEE, thaT IIs thEe quESTIon.",
                date = LocalDate.of(2030, 8, 11)
            ),
            JournalEntry(
                id = 4L,
                title = "What to do",
                content = "To Be or Not To bEEE, thaT IIs thEe quESTIon.",
                date = LocalDate.of(2030, 8, 11)
            )
        )


        HomeBody(jl)

    }
}
// add a randon thing like task with habit tracker
// journal app      ✨✨✨✨✨✨✨✨ (excalidraw canvas with date stamp)
// budget tracker   ✨✨✨
// ✨ each page ->[toolbar] text blob +images + fun doodles + customizable backgrounds

/*\
[tools] {select, draw , text, media}
* PHASE A — Core Journal (Easy)
Text-only journal
One text field
date stamp
Save/load with Room

* PHASE B — Canvas + Drawing
Freehand drawing
Save strokes
Reload strokes

* PHASE C — Movable Text Boxes
Multiple text elements
Drag & resize
Styling

* PHASE D — Images (Later)
Import image
Save URI
Move/scale

* PHASE E — Navigation (Soon)
Calendar view
Search
Tags/Categories

* */