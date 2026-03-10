package com.example.testmbdecompose.login

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value

/**
 * Реализация [LoginComponent].
 * При успешном «Войти» вызывается onLoginSuccess(phoneNumber) — родитель передаст номер на экран PIN.
 */
class DefaultLoginComponent(
    componentContext: ComponentContext,
    private val onLoginSuccess: (phoneNumber: String) -> Unit
) : LoginComponent, ComponentContext by componentContext {

    private val _phoneNumber = MutableValue("")
    override val phoneNumber: Value<String> = _phoneNumber

    override fun onPhoneNumberChange(value: String) {
        _phoneNumber.value = value
    }

    override fun onSubmit() {
        if (_phoneNumber.value.isNotBlank()) {
            onLoginSuccess(_phoneNumber.value.trim())
        }
    }
}
