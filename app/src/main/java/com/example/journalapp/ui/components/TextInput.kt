package com.example.journalapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.journalapp.ui.theme.TextStyles
import com.example.journalapp.ui.theme.TextStyles.inputFieldText

@Composable
fun TextBox(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    icon : ImageVector? = null,
    placeholderText: String? = null
){
    Box(modifier = modifier
        .fillMaxWidth()
        .height(48.dp)
        //.padding(horizontal = 12.dp, vertical = 8.dp)
        .background(Color(0x00FFFFFF), RoundedCornerShape(8.dp))
        .border(1.dp, Color(0x80000000), RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.CenterStart
    ){
        Row(
            modifier = Modifier.padding(6.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if(icon != null)
                Icon(
                    icon,
                    contentDescription = placeholderText
                )

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = inputFieldText,
                decorationBox = {
                    Box(
                        modifier= Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart,

                    ) {
                        if(value.isEmpty() && !placeholderText.isNullOrEmpty())
                            Text(placeholderText, style = TextStyles.placeholderText)
                        it()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}