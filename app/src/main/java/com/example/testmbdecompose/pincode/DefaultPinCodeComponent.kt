package com.example.testmbdecompose.pincode

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value

private const val PIN_LENGTH = 4

/**
 * Реализация [PinCodeComponent].
 * Принимает phoneNumber с экрана логина; при вводе 4 цифр PIN родитель переходит на Main(phoneNumber).
 */
class DefaultPinCodeComponent(
    componentContext: ComponentContext,
    override val phoneNumber: String,
    private val onPinSuccess: () -> Unit
) : PinCodeComponent, ComponentContext by componentContext {

    private val _pin = MutableValue("")
    override val pin: Value<String> = _pin

    override fun onDigit(digit: String) {
        if (_pin.value.length < PIN_LENGTH) {
            _pin.value += digit
            if (_pin.value.length == PIN_LENGTH) {
                onPinSuccess()
            }
        }
    }

    override fun onDelete() {
        if (_pin.value.isNotEmpty()) {
            _pin.value = _pin.value.dropLast(1)
        }
    }
}
