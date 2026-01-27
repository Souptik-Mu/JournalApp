package com.example.journalapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.journalapp.ui.theme.TextStyles.buttonText

@Composable
fun SunsetButton(onClick: () -> Unit,text : String){
    val borderGradient =Brush.radialGradient(
        colors = listOf(
            Color.Transparent,
            Color.White.copy(alpha = 0.4f),
            Color.White.copy(alpha = 0.9f),
        ),
        center = Offset(0f, 0f),
        radius = 200f
    )
    val backgroundGradient = Brush.linearGradient(
        0.00f to Color(0xFF9BB7DE),
        //0.10f to    Color(0xFFEFAABA) , // Rich Sunset Pink (to bottom
        0.05f to    Color(0xFFe2b6c3),
        0.20f to    Color(0xFFFCB6B6),
        1.00f to    Color(0xFFFFE0C1) ,

        start = Offset(x = 0f, y = Float.POSITIVE_INFINITY),
        end = Offset(x = Float.POSITIVE_INFINITY, y = 0f)
    )

    Button(onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .width(160.dp)
            .height(48.dp)
            .border(
                width = 0.35.dp,
                //brush = borderGradient,
                color = Color.Black.copy(0.85f),
                shape = RoundedCornerShape(50)
            )
            .background(brush = backgroundGradient, shape = RoundedCornerShape(50))
            .shadow(
                elevation = 80.dp,
                shape = RoundedCornerShape(50),
                ambientColor = Color(0xFFFBC2EB),
                spotColor = Color(0xFFA6C1EE)
            )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text( text, style= buttonText )
        }
    }
}
@Composable
fun DreamyButton(onClick: () -> Unit) {
    // 1. Define your pastel gradient colors
    val gradientBrush0 = Brush.linearGradient(
        colors = listOf(
            Color(0xFFFBC2EB), // Soft Pastel Pink
            Color(0xFFA6C1EE)  // Soft Pastel Blue
        )
    )
    val borderGradient = Brush.radialGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.9f),
            Color.White.copy(alpha = 0.4f),
            //Color.Transparent,
        ),
        center = Offset(0f, 0f), // Center the effect at the Top-Left corner
        radius = 200f            // Controls how far the border extends along the edge
    )
    Button(
        onClick = onClick,
        // 2. Make the default button colors transparent to show the gradient
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues(), // Removes default padding for the background
        shape = RoundedCornerShape(50),    // Makes it a capsule/pill shape
        modifier = Modifier
            .width(160.dp)
            .height(50.dp)
            // 3. Add a soft colored shadow to make it pop
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(50),
                ambientColor = Color(0xFFFBC2EB),
                spotColor = Color(0xFFA6C1EE)
            )
            .background(brush = gradientBrush0, shape = RoundedCornerShape(50))
            .border(
                width = 1.dp,
                brush = borderGradient,
                shape = RoundedCornerShape(50)
            )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Login",
                color = Color.White,
                fontSize = 20.sp,
                // 4. Use a script-style font if you have one imported,
                // otherwise Cursive is a good system placeholder
                fontFamily = FontFamily.Cursive
            )
        }
    }
}