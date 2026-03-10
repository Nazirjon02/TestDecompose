package com.example.testmbdecompose.login

import com.arkivanov.decompose.value.Value

/**
 * Интерфейс экрана входа (логин).
 *
 * В Decompose компонент — это слой логики: состояние (номер телефона) и действия (изменить номер, отправить).
 * UI описан отдельно в [LoginContent] и получает этот интерфейс, чтобы показывать и обновлять данные.
 */
interface LoginComponent {
    /** Текущий введённый номер телефона. Value позволяет подписаться из Compose через subscribeAsState(). */
    val phoneNumber: Value<String>
    /** Вызывается при каждом изменении текста в поле номера. */
    fun onPhoneNumberChange(value: String)
    /** Вызывается при нажатии кнопки «Войти»; при успехе вызывается onLoginSuccess с введённым номером. */
    fun onSubmit()
}
