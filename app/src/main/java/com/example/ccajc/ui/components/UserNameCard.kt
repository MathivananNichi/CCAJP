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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.design_system.ibmMono
import com.example.ccajc.ui.theme.AppColors

@Composable
fun UserNameCard(userName: String) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(color = AppColors.Ink)
            .size(44.dp), contentAlignment = Alignment.Center
    ) {
        Text(
            getStringValue(userName),
            style = AppTextStyles.style12Bold.copy(letterSpacing = 0.6.sp)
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