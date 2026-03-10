package com.example.testmbdecompose.scanner

/**
 * Интерфейс экрана сканера QR.
 *
 * Единственное действие — «Назад»: при вызове onBack родитель (AppComponent) сделает pop()
 * и вернёт пользователя на главный экран.
 */
interface ScannerComponent {
    fun onBack()
}
