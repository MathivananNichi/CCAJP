package com.example.ccajc.ui.screens.work_orders

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SettingsOverscan
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.ccajc.R
import com.example.ccajc.ui.components.CustomAppBar
import com.example.ccajc.ui.components.CustomButton
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.design_system.WorkOrderModifier
import com.example.ccajc.ui.design_system.ibmSans
import com.example.ccajc.ui.model.DummyConstants
import com.example.ccajc.ui.screens.work_orders.components.WorkOrdersCard
import com.example.ccajc.ui.screens.work_orders.viewmodel.WorkOrderViewModel
import com.example.ccajc.ui.theme.AppColors
import com.example.ccajc.ui.utils.WorkEnums

@Composable
fun WorkOrderScreen(navController: NavHostController) {
    val viewmodel: WorkOrderViewModel = viewModel()
    Scaffold(
        topBar = { CustomAppBar(isMainHeader  = true, navController = navController) },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)

        ) {

            Column {
                messengerIcon()
                Row(modifier = Modifier.padding(20.dp)) {
                    Column {
                        Text("Work orders", style = AppTextStyles.style26SemiBoldInk.ibmSans)
                        Text(
                            "L-03 · Shift A · 6 active · 1 blocked",
                            style = AppTextStyles.style13RegularInkTertiary.ibmSans
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    CustomButton(
                        title = "Scan work order",
                        onClick = {},
                        style = AppTextStyles.style18SemiBoldWhite.ibmSans,
                        backgroundColor = AppColors.Accent,
                        icon = {
                            Icon(
                                Icons.Default.SettingsOverscan,
                                contentDescription = null
                            )
                        })
                }

                CustomTabBar(viewmodel)
                SearchBar()
                Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                    LazyColumn {
                        items(10) { index ->
                            WorkOrdersCard(WorkEnums.INPROGRESS)
                            if (index < 10) {
                                Spacer(modifier = Modifier.padding(10.dp))
                            }
                        }
                    }

                }
            }
        }
    }

}

@Composable
fun instagramIcon() {
    val instaColors = listOf(Color.Yellow, Color.Red, Color.Magenta)
    Canvas(
        modifier = Modifier
            .size(200.dp)
            .padding(16.dp)
    ) {
        drawRoundRect(
            brush = Brush.linearGradient(colors = instaColors),
            cornerRadius = CornerRadius(60f, 60f),
            style = Stroke(width = 15f, cap = StrokeCap.Round)
        )
        drawCircle(
            brush = Brush.linearGradient(colors = instaColors),
            radius = 45f,
            style = Stroke(width = 15f, cap = StrokeCap.Round)
        )
        drawCircle(
            brush = Brush.linearGradient(colors = instaColors),
            radius = 13f,
            center = Offset(this.size.width * .80f, this.size.height * 0.20f),
        )
    }
}

@Composable
fun messengerIcon() {
    val colors = listOf(Color(0xFF02b8f9), Color(0xFF0277fe))
    Canvas(
        modifier = Modifier
            .size(100.dp)
            .padding(16.dp)
    ) {

        val trianglePath = Path().let {
            it.moveTo(this.size.width * .20f, this.size.height * .77f)
            it.lineTo(this.size.width * .20f, this.size.height * 0.95f)
            it.lineTo(this.size.width * .37f, this.size.height * 0.86f)
            it.close()
            it
        }

        val electricPath = Path().let {
            it.moveTo(this.size.width * .20f, this.size.height * 0.60f)
            it.lineTo(this.size.width * .45f, this.size.height * 0.35f)
            it.lineTo(this.size.width * 0.56f, this.size.height * 0.46f)
            it.lineTo(this.size.width * 0.78f, this.size.height * 0.35f)
            it.lineTo(this.size.width * 0.54f, this.size.height * 0.60f)
            it.lineTo(this.size.width * 0.43f, this.size.height * 0.45f)
            it.close()
            it
        }

        drawOval(
            Brush.verticalGradient(colors = colors),
            size = Size(this.size.width, this.size.height * 0.95f)
        )

        drawPath(
            path = trianglePath,
            Brush.verticalGradient(colors = colors),
            style = Stroke(width = 15f, cap = StrokeCap.Round)
        )

        drawPath(path = electricPath, color = Color.Red)

    }
}
@Composable
fun SearchBar() {
    Row(
        modifier = Modifier.padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        var text by remember { mutableStateOf("") }

        BasicTextField(
            value = text,
            modifier = Modifier.weight(1f),
            onValueChange = { text = it },
            decorationBox = { innerTextField ->
                Row(
                    Modifier
                        .WorkOrderModifier(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, contentDescription = "Email")
                    Spacer(modifier = Modifier.width(8.dp))
                    Box {
                        if (text.isEmpty()) {
                            Text(
                                text = stringResource(R.string.searchText),
                                style = AppTextStyles.style13RegularInkTertiary.copy(
                                    color = AppColors.InkMuted,
                                ).ibmSans
                            )
                        }
                        innerTextField()
                    }
//
                }
            },
            textStyle = TextStyle(
                color = Color.Black,
                fontSize = 16.sp
            )
        )
        SearchBarCard(stringResource(R.string.filter), Icons.Default.FilterAlt)
        SearchBarCard(stringResource(R.string.sapSync), Icons.Default.Sync)

    }

}


@Composable
fun CustomTabBar(viewmodel: WorkOrderViewModel) {
    val selectedIndex by viewmodel.selectedIndex.collectAsState()
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                drawLine(
                    color = AppColors.Line,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                    strokeWidth = 1.dp.toPx()
                )
            }
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        items(DummyConstants.workOrderTabBar.size) { index ->
            val model = DummyConstants.workOrderTabBar[index]
            TabBarTextCard(
                stringResource(model.title),
                model.count,
                selectedIndex == index
            ) {
                viewmodel.updateIndex(index)
            }
        }
    }
}

@Composable
fun TabBarTextCard(title: String, count: Int, isSelected: Boolean = false, onTap: () -> Unit) {
    val textColor: Color = if (isSelected) AppColors.Accent else AppColors.InkSecondary
    val lineColor: Color = if (isSelected) AppColors.Accent else AppColors.Transparent

    val countColor: Color = if (isSelected) AppColors.Accent else AppColors.InkSecondary
    val countBgColor: Color = if (isSelected) AppColors.AccentSoft else AppColors.SurfaceSecondary
    Row(
        modifier = Modifier
            .drawBehind {
                drawLine(
                    color = lineColor,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                    strokeWidth = 1.dp.toPx()
                )
            }.clickable { onTap() }
            .padding(bottom = 12.dp)
            .padding(horizontal = 16.dp)
            ,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            title,
            style = AppTextStyles.style14SemiBoldInk.copy(color = textColor)
        )
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .background(color = countBgColor)
                .padding(horizontal = 7.dp, vertical = 2.dp)
        ) {
            Text(
                count.toString(),
                style = AppTextStyles.style12SemiBoldAccentSoft.ibmSans.copy(color = countColor)
            )
        }
    }
}

@Composable
private fun SearchBarCard(title: String, icon: ImageVector) {
    Row(
        modifier = Modifier
            .WorkOrderModifier()
            .padding(vertical = 6.dp, horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = "Email")
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, style = AppTextStyles.style16SemiBoldInk.ibmSans)

    }
}


@Preview(showBackground = true, device = Devices.TABLET)
@Composable
fun GreetingPreview() {
    WorkOrderScreen(rememberNavController())

}