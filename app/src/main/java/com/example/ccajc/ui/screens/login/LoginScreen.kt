@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.ccajc.ui.screens.login

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ccajc.ui.screens.login.components.LeftPanel
import com.example.ccajc.ui.screens.login.components.LoginAppBar
import com.example.ccajc.ui.screens.login.components.RightPanel
import com.example.ccajc.ui.theme.CCAJCTheme

@Composable
fun LoginScreen() {


    Scaffold(
        topBar = { LoginAppBar() },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),

            ) {


            LeftPanel(modifier = Modifier.weight(1f))
            VerticalDivider()
            RightPanel(modifier = Modifier.weight(1f))
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CCAJCTheme {
        LoginScreen()
    }
}