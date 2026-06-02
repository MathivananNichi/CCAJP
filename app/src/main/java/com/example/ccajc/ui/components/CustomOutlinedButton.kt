package com.example.ccajc.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.theme.AppColors

@Composable
fun CustomOutlinedButton(
    title: String,
    modifier: Modifier = Modifier,
    style: TextStyle? = null,
    onClick: () -> Unit,
    borderColor: Color? = null,
    backgroundColor: Color? = null,
    icon: (@Composable () -> Unit)? = null,
    height: Dp=70.dp,
    width: Dp=0.dp
) {

    OutlinedButton(
        modifier = modifier.height(height).width(width) ,
        border = BorderStroke(
            width = 0.5.dp,
            color = borderColor ?: AppColors.LineSecondary
        ),
        shape = RoundedCornerShape(8.dp),
        onClick = onClick, colors = ButtonDefaults.outlinedButtonColors(

            containerColor = backgroundColor ?: Color.White,
            disabledContentColor = Color.Black,
            disabledContainerColor = Color.White,

            )
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (icon != null) icon()


            Text(title, style = style ?: AppTextStyles.TextStyleSurface18SemiBold)
        }
    }
}