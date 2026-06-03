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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
                modifier = Modifier.weight(0.1f),
            ) {
                Text("WO-26-04782", style = AppTextStyles.style16SemiBoldInk.ibmMono)
                Text(
                    "DUE 27 MAY • L-03",
                    style = AppTextStyles.style13RegularInkTertiary.copy(fontSize = AppFontSize.TextSize12).ibmMono
                )
            }
            Column(
                modifier = Modifier.weight(0.3f),
            ) {
                Text("BRAKE HOSE 6.5MM × 1200", style = AppTextStyles.style15MediumInk.ibmSans)
                Text(
                    "Stage 5 of 5 • In progress",
                    style = AppTextStyles.style12RegularInkTertiary.ibmSans
                )
            }
           ProgressBar(status,Modifier.weight(0.1f),200.toDouble(),300.toDouble())
            Column(
                modifier = Modifier.weight(0.3f),
            ) {
                Text("BRAKE HOSE 6.5MM × 1200")
            }
        }
    }
}

@Composable
fun ProgressBar(status: WorkEnums, modifier: Modifier, currentValue: Double, totalValue: Double) {
    Column(
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("${currentValue.toInt()}/${totalValue.toInt()}", style = AppTextStyles.style10SemiBoldInk.ibmMono)
            Text("${((currentValue/totalValue) * 100).toInt()}%", style = AppTextStyles.style10SemiBoldInk.ibmMono)
        }
        BoxWithConstraints {
            val parentWidth = maxWidth
            val percentange = (10 / 100f)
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
                        .width((parentWidth * percentange))
                        .height(4.dp)
                        .background(
                            color = AppColors.Success,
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