package com.example.ccajc.ui.theme

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable

object AppBarTheme {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun colors() = TopAppBarDefaults.topAppBarColors(
        containerColor = AppColors.Purple40,
        titleContentColor = AppColors.Ink,
        navigationIconContentColor = AppColors.Ink,
        actionIconContentColor = AppColors.Ink
    )
}