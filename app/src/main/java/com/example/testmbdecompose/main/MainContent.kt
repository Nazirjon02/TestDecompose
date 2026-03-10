package com.example.testmbdecompose.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.example.testmbdecompose.main.tabs.HistoryScreen
import com.example.testmbdecompose.main.tabs.MoreScreen

/**
 * UI главного экрана: нижняя панель с вкладками (Главная, Платежи, Сканер, История, Ещё)
 * и контент выбранной вкладки. Кнопка «Сканер» открывает экран сканера через component.openScanner().
 */
@Composable
fun MainContent(component: MainComponent) {
    val selectedTab by component.selectedTab.subscribeAsState()
    val homeStack by component.homeStack.subscribeAsState()
    val paymentsStack by component.paymentsStack.subscribeAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            Box {
                NavigationBar(modifier = Modifier.padding(bottom = 24.dp)) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { component.selectTab(0) },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Главная") },
                        label = { Text("Главная") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { component.selectTab(1) },
                        icon = { Icon(Icons.Default.Payment, contentDescription = "Платежи") },
                        label = { Text("Платежи") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = component::openScanner,
                        icon = { Icon(Icons.Default.QrCodeScanner, contentDescription = "Сканер") },
                        label = { Text("Сканер") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { component.selectTab(2) },
                        icon = { Icon(Icons.Default.History, contentDescription = "История") },
                        label = { Text("История") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { component.selectTab(3) },
                        icon = { Icon(Icons.Default.Settings, contentDescription = "Ещё") },
                        label = { Text("Ещё") }
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (selectedTab) {
                // Вкладка Home: собственный стек (список / детали)
                0 -> when (val child = homeStack.active.instance) {
                    is HomeChild.List -> HomeListContent(
                        component = child.component,
                        phoneNumber = component.phoneNumber
                    )
                    is HomeChild.Details -> HomeDetailsContent(
                        component = child.component,
                        phoneNumber = component.phoneNumber
                    )
                }

                // Вкладка Payments: собственный стек (список / детали)
                1 -> when (val child = paymentsStack.active.instance) {
                    is PaymentsChild.List -> PaymentsListContent(component = child.component)
                    is PaymentsChild.Details -> PaymentsDetailsContent(component = child.component)
                }

                // Остальные вкладки — простые экраны без вложенной навигации
                2 -> HistoryScreen()
                3 -> MoreScreen()

                else -> Unit
            }
        }
    }
}
