package com.example.testmbdecompose.main

import com.arkivanov.decompose.ComponentContext

/**
 * Реализация списка для вкладки Home.
 * Вся навигация наружу делается через onOpenDetails(id), а сам переход
 * обрабатывается в [DefaultMainComponent] через homeNavigation.
 */
class DefaultHomeListComponent(
    componentContext: ComponentContext,
    private val onOpenDetailsRequested: (Long) -> Unit
) : HomeListComponent, ComponentContext by componentContext {

    override fun onOpenDetails(id: Long) {
        onOpenDetailsRequested(id)
    }
}

/**
 * Реализация экрана деталей для вкладки Home.
 */
class DefaultHomeDetailsComponent(
    componentContext: ComponentContext,
    override val id: Long,
    private val onBackCallback: () -> Unit
) : HomeDetailsComponent, ComponentContext by componentContext {

    override fun onBack() {
        onBackCallback()
    }
}
