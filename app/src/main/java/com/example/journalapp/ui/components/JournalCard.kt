package com.example.journalapp.ui.components

import android.content.res.Configuration
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.journalapp.R
import com.example.journalapp.backend.JournalEntry
import com.example.journalapp.ui.theme.JournalAppTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.compose.ui.graphics.BlurEffect
import com.example.journalapp.ui.theme.TextStyles
import com.example.journalapp.ui.theme.clippedShadow


@Composable
fun JournalCard(journal : JournalEntry, onClick: ()-> Unit){ // here can be added events

    Surface(
        shape= RoundedCornerShape(12.dp),
        color = Color(0x60FFFFFF),//Color.Transparent,
        border = BorderStroke(1.dp, Color.White),
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .height(150.dp)
            .clippedShadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(20.dp),
                clip = true,
                ambientColor = Color.Red.copy(alpha = 0.8f),
                spotColor = Color.Blue.copy(alpha = 1f)
            )
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.25f),
                        Color.White.copy(alpha = 0.05f)
                    )
                )
            )
            .innerShadow(
                shape = RoundedCornerShape(20.dp),
                shadow = Shadow(
                    radius = 8.dp,
                    spread= 2.dp,
                    color= Color.White
                )
            )
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ){
                onClick()
            }
    ) {

        Box( // suppose to blur the background (BUt it doesn't)
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer{
                    renderEffect = BlurEffect(
                        10f,10f
                    )
                }
        )// apply a image( a transparent one) / white with transparency | add blur
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
                .background(Color.Transparent),
            verticalArrangement = Arrangement.spacedBy(4.dp)

        ) {
            Text(journal.title,  style= TextStyles.subHeadingText)
            Row(modifier = Modifier
                .padding(4.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(Icons.Default.DateRange,"dateIcon", tint = Color.Black.copy(0.5f))
                Spacer(Modifier.width(2.dp))
                Text(journal.date.format(DateTimeFormatter.ofPattern("MMM d, yyyy")))
            }
            Text(
                text=journal.content,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                style = TextStyles.bodyText
            )

        }
    }

}




@RequiresApi(Build.VERSION_CODES.S)
@Preview(name = "Light Mode",showBackground = true)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable
fun JCardPreview(){
    JournalAppTheme {
        val j = JournalEntry(1,
            "Thoughts on the Future",
            "Feeling a bit reflective. Lots of" +
                    " decisions to make about my " + // remove space in new line
                    "career path " + "and how to not defenestrate myself.",
            LocalDate.now() // LocalDate.of(2026, 1, 24)
            )
        Box(contentAlignment = Alignment.Center) {
            Image(painterResource(R.drawable.backg5),
                "",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )
            JournalCard(journal = j,{})
        }
    }

}