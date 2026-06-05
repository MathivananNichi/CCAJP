package com.example.ccajc.ui.screens.work_orders.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ccajc.ui.design_system.AppFontSize
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.design_system.Sizes
import com.example.ccajc.ui.design_system.ibmMono
import com.example.ccajc.ui.design_system.ibmSans
import com.example.ccajc.ui.theme.AppColors
import com.example.ccajc.ui.utils.WorkEnums

@Composable
fun WorkOrdersCard(status: WorkEnums) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(Sizes.Radius8))
            .border(width = 1.dp, color = AppColors.Line, shape = RoundedCornerShape(Sizes.Radius8))
            .background(color = AppColors.Surface)
            .padding(Sizes.Padding16)
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(0.2f),
            ) {
                Text("WO-26-04782", style = AppTextStyles.style16SemiBoldInk.ibmMono)
                Text(
                    "DUE 27 MAY • L-03",
                    style = AppTextStyles.style13RegularInkTertiary.copy(fontSize = AppFontSize.TextSize12).ibmMono
                )
            }
            Column(
                modifier = Modifier.weight(0.5f),
            ) {
                Text("BRAKE HOSE 6.5MM × 1200", style = AppTextStyles.style15MediumInk.ibmSans)
                Text(
                    "Stage 5 of 5 • In progress",
                    style = AppTextStyles.style12RegularInkTertiary.ibmSans
                )
            }
            ProgressBar(status, Modifier.weight(0.2f), 200.toDouble(), 300.toDouble())
            StatusCard(status, Modifier.weight(0.2f))
            Icon(

                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.weight(0.1f),
            )
        }
    }
}

@Composable
fun StatusCard(status: WorkEnums, modifier: Modifier) {
    val backgroundColor: Color?
    val textColor: Color?
    val iconData: ImageVector?
    val labelText: String?
    when (status) {
        WorkEnums.INPROGRESS -> {
            textColor = AppColors.Accent
            backgroundColor = AppColors.AccentSoft
            iconData = Icons.Default.PlayArrow
        }

        WorkEnums.READYTOSTART -> {
            textColor = AppColors.Success
            backgroundColor = AppColors.SuccessSoft
            iconData = Icons.Default.PlayArrow

        }

        WorkEnums.COMPLETED -> {
            textColor = AppColors.Success
            backgroundColor = AppColors.SuccessSoft
            iconData = Icons.Default.PlayArrow
        }

        WorkEnums.BLOCKED -> {
            textColor = AppColors.Blocked
            backgroundColor = AppColors.BlockedSoft
            iconData = Icons.Default.PlayArrow
        }

        WorkEnums.QUEUED -> {
            textColor = AppColors.Accent
            backgroundColor = AppColors.Warning
            iconData = Icons.Default.PlayArrow
        }
    }

    Box(modifier = modifier) {
        Row {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(Sizes.Radius999))
                    .background(backgroundColor)

            ) {
                Row(
                    modifier = Modifier.padding(
                        start = Sizes.Padding6,
                        end = Sizes.Padding8,
                        top = Sizes.Padding2,
                        bottom = Sizes.Padding2
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        iconData,
                        contentDescription = null,
                        tint = textColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        status.title,
                        style = AppTextStyles.style12SemiBoldWhite.copy(
                            color = textColor,
                            fontWeight = FontWeight.W700,
                        ).ibmMono
                    )

                }
            }
        }
    }
}

@Composable
fun ProgressBar(status: WorkEnums, modifier: Modifier, currentValue: Double, totalValue: Double) {

    val progressColor = when (status) {
        WorkEnums.INPROGRESS -> AppColors.Accent
        WorkEnums.READYTOSTART -> AppColors.Accent
        WorkEnums.COMPLETED -> AppColors.Success
        WorkEnums.BLOCKED -> AppColors.Danger
        WorkEnums.QUEUED -> AppColors.Warning
    }
    Column(
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "${currentValue.toInt()}/${totalValue.toInt()}",
                style = AppTextStyles.style10SemiBoldInk.ibmMono
            )
            Text(
                "${((currentValue / totalValue) * 100).toInt()}%",
                style = AppTextStyles.style10SemiBoldInk.ibmMono
            )
        }
        BoxWithConstraints {
            val parentWidth = maxWidth
            val percentage = (currentValue / totalValue).toFloat()
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(
                        color = AppColors.AccentSoft,
                        shape = RoundedCornerShape(2.dp)
                    )
            ) {
                Box(
                    modifier = Modifier
                        .width((parentWidth * percentage))
                        .height(4.dp)
                        .background(
                            color = progressColor,
                            shape = RoundedCornerShape(2.dp)
                        )
                )
            }
        }

    }
}

@Preview(showBackground = true, device = Devices.TABLET)
@Composable
private fun WorkOrdersCardPreview() {
    WorkOrdersCard(WorkEnums.INPROGRESS)
}