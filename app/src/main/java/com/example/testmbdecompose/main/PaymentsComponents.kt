package com.example.testmbdecompose.main

import com.arkivanov.decompose.ComponentContext

/**
 * Реализация списка для вкладки Payments.
 */
class DefaultPaymentsListComponent(
    componentContext: ComponentContext,
    private val onOpenDetailsRequested: (Long) -> Unit
) : PaymentsListComponent, ComponentContext by componentContext {

    override fun onOpenDetails(id: Long) {
        onOpenDetailsRequested(id)
    }
}

/**
 * Реализация экрана деталей для вкладки Payments.
 */
class DefaultPaymentsDetailsComponent(
    componentContext: ComponentContext,
    override val id: Long,
    private val onBackCallback: () -> Unit
) : PaymentsDetailsComponent, ComponentContext by componentContext {

    override fun onBack() {
        onBackCallback()
    }
}
