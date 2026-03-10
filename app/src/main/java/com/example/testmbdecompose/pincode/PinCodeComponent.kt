package com.example.testmbdecompose.pincode

import com.arkivanov.decompose.value.Value

/**
 * Интерфейс экрана ввода PIN-кода.
 * Номер телефона передаётся с экрана логина для отображения (и дальше на главный экран).
 */
interface PinCodeComponent {
    /** Номер телефона, с которым вошли (передан с экрана логина). */
    val phoneNumber: String
    val pin: Value<String>
    fun onDigit(digit: String)
    fun onDelete()
}
