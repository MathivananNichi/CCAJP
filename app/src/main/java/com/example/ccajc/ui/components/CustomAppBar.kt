package com.example.ccajc.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowLeft
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ccajc.R
import com.example.ccajc.ui.design_system.AppFontSize
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.design_system.Sizes
import com.example.ccajc.ui.design_system.controlCardStyle
import com.example.ccajc.ui.design_system.ibmMono
import com.example.ccajc.ui.design_system.ibmSans
import com.example.ccajc.ui.theme.AppBarTheme
import com.example.ccajc.ui.theme.AppColors
import java.util.Locale
import java.util.Locale.getDefault

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(
    title: String = "",
    subTitle: String = "",
    isMainHeader: Boolean = false,
    navController: NavController
) {

    TopAppBar(
        expandedHeight = 64.dp, modifier = Modifier.drawBehind {

            drawLine(
                color = AppColors.Line,
                start = Offset(0f, size.height),
                end = Offset(size.width, size.height),
                strokeWidth = 2.dp.toPx()
            )
        },

        title = {
            val canGoBack = navController.previousBackStackEntry != null
            Box(
                modifier = Modifier
                    .padding(start = 12.dp)

            ) {
                Row() {
                    if (!isMainHeader && canGoBack)
                        NavCard {
                            navController.popBackStack()
                        }
                    if (isMainHeader) HomeCard()
                    else DefaultCard(title, subTitle)
                }
            }
        },
        actions = {
            Row(
                modifier = Modifier.padding(end = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                if(!isMainHeader)
                WorkOrder()
                WifiWithTime()
                VerticalDivider(modifier = Modifier.padding(bottom = 8.dp))
                ProfileCard()
            }
        }, colors = AppBarTheme.colors()
    )
}

@Composable
fun NavCard(onBackTap: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(44.dp)
            .border(
                width = 1.dp,
                color = AppColors.Line,
                shape = RoundedCornerShape(Sizes.Radius8)
            )
            .clickable {
                onBackTap()
            }
    ) {
        Icon(
            Icons.Default.ArrowBack,
            contentDescription = null,
        )
    }
}

@Composable
private fun WorkOrder() {
    Box(
        modifier = Modifier.controlCardStyle()
    ) {
        Column() {
            Text(
                stringResource(R.string.workOrder),
                style = AppTextStyles.style10SemiBoldInkTertiary.ibmSans
            )
            Text("WO-26-04781", style = AppTextStyles.style14SemiBoldInk.ibmMono)
        }
    }
}

@Composable
private fun WifiWithTime() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(Icons.Default.Wifi, contentDescription = "wifi", tint = AppColors.InkTertiary)
        Text("14:32", style = AppTextStyles.style13RegularInkSecondary)
    }
}

@Composable
private fun ProfileCard() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .background(color = AppColors.AccentSoft)
                .size(36.dp), contentAlignment = Alignment.Center
        ) {
            Text(
                text = "AV", style = AppTextStyles.appBarProfileHeader
            )
        }
        Column() {
            Text(
                text = "OP-2841 · A. Kumar", style = AppTextStyles.appBarProfileTitle
            )

            Text(
                text = "Operator".uppercase(getDefault()),
                style = AppTextStyles.appBarProfileSubTitle
            )
        }
    }
}

@Composable
private fun DefaultCard(title: String, subTitle: String) {
    Column(
        modifier = Modifier.padding(start = 12.dp)
    ) {
        Text(
            text = title, style = AppTextStyles.appBarTitle
        )
        Text(
            text = subTitle, style = AppTextStyles.appBarSubTitle
        )
    }
}

@Composable
private fun HomeCard() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        UserNameCard("NIII", size = 32.dp, radius = 6.dp)
        Text(
            stringResource(R.string.controlCard).uppercase(getDefault()),
            style = AppTextStyles.controlCardTitle
        )
    }
}

