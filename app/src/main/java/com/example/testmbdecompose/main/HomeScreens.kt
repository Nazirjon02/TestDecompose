package com.example.testmbdecompose.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Экран списка во вкладке Home.
 * Показывает номер телефона и кнопку перехода на детали.
 */
@Composable
fun HomeListContent(
    component: HomeListComponent,
    phoneNumber: String
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Home: список", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        if (phoneNumber.isNotBlank()) {
            Text(
                text = "Вы вошли как: $phoneNumber",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { component.onOpenDetails(1L) }) {
            Text("Открыть детали (id = 1)")
        }
    }
}

/**
 * Экран деталей во вкладке Home.
 * Показывает id и кнопку «Назад» (возврат по стеку только внутри вкладки Home).
 */
@Composable
fun HomeDetailsContent(
    component: HomeDetailsComponent,
    phoneNumber: String
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Home: детали id = ${component.id}",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        if (phoneNumber.isNotBlank()) {
            Text(
                text = "Вы вошли как: $phoneNumber",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = component::onBack) {
            Text("Назад к списку Home")
        }
    }
}

