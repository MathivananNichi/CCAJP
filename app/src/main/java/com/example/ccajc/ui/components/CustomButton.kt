package com.example.ccajc.ui.components


import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
fun CustomButton(
    title: String,
    modifier: Modifier = Modifier,
    style: TextStyle? = null,
    onClick: () -> Unit,
    backgroundColor: Color? = null,
    contentColor: Color? = null,
    icon: (@Composable () -> Unit)? = null,
    height: Dp = 70.dp,
    width: Dp = 0.dp
) {

    Button(
        modifier = modifier
            .height(height)
            .then(
                if (width > 0.dp) Modifier.width(width)
                else Modifier
            ),
        shape = RoundedCornerShape(8.dp),
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor ?: AppColors.Accent,
            contentColor = contentColor ?: AppColors.White,
            disabledContainerColor = AppColors.LineSecondary,
            disabledContentColor = AppColors.White
        )
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            icon?.invoke()

            Text(
                text = title,
                style = style
                    ?: AppTextStyles.TextStyleSurface18SemiBold.copy(color = AppColors.White)
            )
        }
    }
}