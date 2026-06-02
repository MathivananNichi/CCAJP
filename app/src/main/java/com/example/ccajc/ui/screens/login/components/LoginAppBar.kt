@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.ccajc.ui.screens.login.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cached
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.theme.AppColors

@Composable
fun LoginAppBar() {
    TopAppBar(
        modifier = Modifier.height(58.dp),
        title = {
            Row(
                modifier = Modifier.padding(top = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    "FARIDABAD · LINE 03",
                    style = AppTextStyles.loginAppBarTitle,

                    )
                Text(
                    "-",
                    style = AppTextStyles.loginAppBarTitle.copy(color = AppColors.White.copy(alpha = 0.5f)),

                    )
                Text(
                    "TAB-A2-014",
                    style = AppTextStyles.loginAppBarTitle.copy(color = AppColors.White.copy(alpha = 0.5f)),

                    )

            }
        },
        actions = {
            Row(
                modifier = Modifier.padding(top = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Icon(
                    Icons.Default.Wifi,

                    contentDescription = "wifi",
                    tint = AppColors.White,
                    modifier = Modifier.size(20.dp)

                )
                Icon(
                    Icons.Default.Cached,
                    contentDescription = "cahced",
                    tint = AppColors.White,
                    modifier = Modifier.size(20.dp)
                )

                Text(
                    "14:32 · 25 May",
                    style = AppTextStyles.loginAppBarTitle,
                    modifier = Modifier.padding(end = 20.dp)

                )
            }
        },

        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = AppColors.Ink,
            titleContentColor = AppColors.White,
            navigationIconContentColor = AppColors.Ink,
            actionIconContentColor = AppColors.Ink
        ),
    )
}