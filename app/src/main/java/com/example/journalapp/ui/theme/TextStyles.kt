package com.example.journalapp.ui.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object TextStyles {
    val headingText = TextStyle(
        fontFamily = FontFamily.Cursive,
        fontWeight = FontWeight.SemiBold,
        fontSize = 48.sp,
        /*drawStyle = Stroke(
            width = 4f,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )*/

    )
    val subHeadingText : TextStyle = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        //lineHeight = 34.sp,
        letterSpacing = 2.sp,
    )
    val bodyText : TextStyle = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 19.sp,
        letterSpacing = 2.sp,
    )
    val helperText = TextStyle()
    val errorText = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 10.sp,
        //lineHeight = 24.sp,
        letterSpacing = 2.sp,
        color = Color.Red
    )
    val placeholderText = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.ExtraLight,
        fontSize = 10.sp,
        //lineHeight = 24.sp,
        letterSpacing = 2.sp,
        color = Color.Gray
    )
    val inputFieldText = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        //lineHeight = 24.sp,
        letterSpacing = 0.5.sp,
        color = Color.Black
    )
    val buttonText = TextStyle(
        fontFamily = FontFamily.Cursive,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        letterSpacing = 1.5.sp,
        color = Color.Black,//,
        shadow = Shadow(
            color = Color(0xFFFFFFFF),
            offset = Offset(2f, 2f),
            blurRadius = 1f
        ),
    )
}
