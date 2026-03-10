package com.example.testmbdecompose.root

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.example.testmbdecompose.login.LoginContent
import com.example.testmbdecompose.main.MainContent
import com.example.testmbdecompose.pincode.PinCodeContent
import com.example.testmbdecompose.scanner.ScannerContent

/**
 * Корневой UI приложения на Compose.
 *
 * Подписывается на стек навигации из [AppComponent], берёт текущий активный экран
 * и рисует соответствующий контент (Login, PinCode, Main или Scanner).
 */
@Composable
fun AppContent(component: AppComponent) {
    // Преобразуем Value<ChildStack> в Compose State, чтобы при смене стека UI перерисовывался
    val childStackState = component.childStack.subscribeAsState()
    // active — текущий экран на вершине стека; instance — наш Child (Login/PinCode/Main/Scanner)
    val child = childStackState.value.active.instance
    when (child) {
        is AppComponent.Child.Login -> LoginContent(component = child.component)
        is AppComponent.Child.PinCode -> PinCodeContent(component = child.component)
        is AppComponent.Child.Main -> MainContent(component = child.component)
        is AppComponent.Child.Scanner -> ScannerContent(component = child.component)
    }
}
