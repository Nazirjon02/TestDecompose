package com.example.testmbdecompose.pincode

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState

private const val PIN_LENGTH = 4

/**
 * UI экрана PIN-кода: 4 точки (заполнены по количеству введённых цифр), цифровая клавиатура и кнопка «Забыли пин?».
 */
@Composable
fun PinCodeContent(component: PinCodeComponent) {
    val pin by component.pin.subscribeAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Введите PIN-код",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = component.phoneNumber.ifEmpty { "Номер не передан" },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(32.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(PIN_LENGTH) { index ->
                PinDot(filled = index < pin.length)
            }
        }
        Spacer(modifier = Modifier.height(48.dp))
        PinKeyboard(
            onDigit = component::onDigit,
            onDelete = component::onDelete
        )
        Spacer(modifier = Modifier.height(24.dp))
        TextButton(onClick = { }) {
            Text("Забыли пин-код?", color = MaterialTheme.colorScheme.primary)
        }
    }
}

/** Один кружок индикатора PIN: заполнен или пустой. */
@Composable
private fun PinDot(filled: Boolean) {
    val color = if (filled) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    Card(
        modifier = Modifier.size(24.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = color)
    ) {}
}

/** Цифровая клавиатура 0–9 и кнопка удаления. */
@Composable
private fun PinKeyboard(
    onDigit: (String) -> Unit,
    onDelete: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        listOf(
            listOf("1", "2", "3"),
            listOf("4", "5", "6"),
            listOf("7", "8", "9"),
            listOf("", "0", "del")
        ).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
            ) {
                row.forEach { key ->
                    when (key) {
                        "" -> Spacer(modifier = Modifier.size(72.dp, 56.dp))
                        "del" -> PinKey(label = "⌫", onClick = onDelete, modifier = Modifier.size(72.dp, 56.dp))
                        else -> PinKey(label = key, onClick = { onDigit(key) }, modifier = Modifier.size(72.dp, 56.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun PinKey(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, style = MaterialTheme.typography.titleLarge)
        }
    }
}
