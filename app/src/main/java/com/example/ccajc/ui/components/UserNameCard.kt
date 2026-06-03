package com.example.ccajc.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.design_system.ibmMono
import com.example.ccajc.ui.theme.AppColors
import org.w3c.dom.Text

@Composable
fun UserNameCard(userName: String, size: Dp? = null,radius: Dp? = null, fontSize: TextUnit? = null) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(radius?:10.dp))
            .background(color = AppColors.Ink)
            .size(size ?: 44.dp), contentAlignment = Alignment.Center
    ) {
        Text(
            getStringValue(userName),
            style = AppTextStyles.style12Bold.copy(
                letterSpacing = 0.6.sp,
                fontSize = fontSize ?: AppTextStyles.style12Bold.fontSize
            )
        )
    }
}

private fun getStringValue(userName: String): String {
    if (userName.trim().isEmpty()) {
        return "";
    }
    if (userName.trim().length < 2) {
        return userName
    }
    return userName.trim().substring(0, 2)
}