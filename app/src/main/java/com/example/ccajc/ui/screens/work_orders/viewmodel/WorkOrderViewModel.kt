package com.example.ccajc.ui.screens.work_orders.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import com.example.ccajc.ui.model.DummyConstants
import kotlinx.coroutines.flow.MutableStateFlow

class WorkOrderViewModel : ViewModel() {
    private val _selectedIndex = MutableStateFlow<Int>(0)
    var selectedIndex: MutableStateFlow<Int> = _selectedIndex

    fun updateIndex(index: Int) {
        selectedIndex.value = index
    }

}