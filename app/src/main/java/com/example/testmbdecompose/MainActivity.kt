package com.example.testmbdecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arkivanov.decompose.defaultComponentContext
import com.example.testmbdecompose.root.AppContent
import com.example.testmbdecompose.root.DefaultAppComponent
import com.example.testmbdecompose.ui.theme.TestMbDecomposeTheme

/**
 * Точка входа в приложение.
 *
 * 1. Создаём корневой компонент Decompose с контекстом, привязанным к жизненному циклу Activity.
 * 2. В setContent рисуем тему и передаём корневой компонент в AppContent — дальше навигация
 *    и экраны управляются уже внутри Decompose (стек в AppComponent).
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Контекст компонента привязан к lifecycle Activity (уничтожается с Activity)
        val root = DefaultAppComponent(
            componentContext = defaultComponentContext()
        )

        setContent {
            TestMbDecomposeTheme {
                AppContent(component = root)
            }
        }
    }
}
