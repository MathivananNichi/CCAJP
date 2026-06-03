package com.example.ccajc.ui.design_system

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ccajc.ui.theme.AppColors

fun Modifier.controlCardStyle(): Modifier {
    return this
        .border(
            width = 1.dp,
            color = AppColors.Line,
            shape = RoundedCornerShape(Sizes.Radius8)
        )
        .background(
            color = AppColors.SurfaceSecondary,
            shape = RoundedCornerShape(Sizes.Radius8)
        )
        .padding(
            horizontal = Sizes.Padding24,
            vertical = Sizes.Padding12
        )
}

fun Modifier.WorkOrderModifier(): Modifier {
    return this
        .border(1.dp, AppColors.LineSecondary, RoundedCornerShape(8.dp))
        .padding(8.dp)
}