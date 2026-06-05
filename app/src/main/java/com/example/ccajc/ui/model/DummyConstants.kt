package com.example.ccajc.ui.model

import androidx.compose.ui.res.stringResource
import com.example.ccajc.R
import com.example.ccajc.ui.model.entity.TabBarUseCase

object DummyConstants {

val workOrderTabBar=listOf<TabBarUseCase>(
    TabBarUseCase(R.string.assignedToMe, count = 3),
    TabBarUseCase(R.string.myLine, count = 5),
    TabBarUseCase(R.string.readyToStart, count = 1),
    TabBarUseCase(R.string.blocked, count = 2)
)
}