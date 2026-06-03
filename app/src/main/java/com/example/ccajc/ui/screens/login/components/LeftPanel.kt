package com.example.ccajc.ui.screens.login.components


import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ccajc.R
import com.example.ccajc.ui.components.UserNameCard
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.theme.AppColors


@Composable
fun LeftPanel(modifier: Modifier) {
    Box(
        modifier = modifier
            .background(color = AppColors.SurfaceSecondary)
            .fillMaxSize()
            .padding(56.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            HeaderCard()
            Spacer(modifier = Modifier.height(50.dp))
            Description()
            Spacer(modifier = Modifier.weight(1f))
            NotifyCard()

        }
    }
}

@Composable
fun NotifyCard() {
    Box(
        modifier = Modifier

            .dottedBorder(
                color = AppColors.LineSecondary,
                cornerRadius = 10.dp
            )
            .padding(12.dp)
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(color = AppColors.White),
            horizontalArrangement = Arrangement.spacedBy(16.dp),

            ) {
            Icon(Icons.Default.WarningAmber, contentDescription = null)
            Text(
                "Device unbinding requires admin authorization · tab-a2-014",
                style = AppTextStyles.TextStyleInkSecondary14
            )
        }
    }
}

@Composable
fun Description() {
    Column() {
        Text(stringResource(R.string.controlCard), style = AppTextStyles.TextStyleBlack40)
        Text(stringResource(R.string.controlCardDescription), style = AppTextStyles.TextStyleGrey14)
    }
}

@Composable
private fun HeaderCard() {
    Column(

    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            UserNameCard("NIII")
            Column(

            ) {
                Text(
                    stringResource(R.string.nichirin),
                    style = AppTextStyles.style14SemiBoldInkTertiary
                )
                Text(
                    stringResource(R.string.autoParts),
                    style = AppTextStyles.style12SemiBoldInkMuted
                )
            }
        }
    }
}

@SuppressLint("ModifierFactoryUnreferencedReceiver")
fun Modifier.dottedBorder(
    color: Color = AppColors.LineSecondary,
    strokeWidth: Dp = 1.dp,
    cornerRadius: Dp = 8.dp
): Modifier = drawBehind {

    drawRoundRect(
        color = color,
        style = Stroke(
            width = strokeWidth.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(8f, 8f),
                0f
            )
        ),
        cornerRadius = CornerRadius(
            cornerRadius.toPx(),
            cornerRadius.toPx()
        )
    )
}