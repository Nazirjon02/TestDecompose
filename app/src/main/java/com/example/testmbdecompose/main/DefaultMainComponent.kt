package com.example.testmbdecompose.main

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value

/**
 * Реализация [MainComponent].
 * phoneNumber передаётся из конфигурации навигации (с экрана PIN).
 *
 * Здесь создаются два независимых стека:
 * - homeStack: список и детали во вкладке Home
 * - paymentsStack: список и детали во вкладке Payments
 */
class DefaultMainComponent(
    componentContext: ComponentContext,
    override val phoneNumber: String,
    private val onOpenScanner: () -> Unit
) : MainComponent, ComponentContext by componentContext {

    private val _selectedTab = MutableValue(0)
    override val selectedTab: Value<Int> = _selectedTab

    // Навигация и стек для вкладки Home
    private val homeNavigation = StackNavigation<HomeConfig>()
    override val homeStack: Value<ChildStack<*, HomeChild>> =
        childStack(
            source = homeNavigation,
            serializer = null, // не сохраняем внутренний стек вкладки
            key = "HomeStack",
            initialConfiguration = HomeConfig.List,
            handleBackButton = false,
            childFactory = ::createHomeChild
        )

    // Навигация и стек для вкладки Payments
    private val paymentsNavigation = StackNavigation<PaymentsConfig>()
    override val paymentsStack: Value<ChildStack<*, PaymentsChild>> =
        childStack(
            source = paymentsNavigation,
            serializer = null, // не сохраняем внутренний стек вкладки
            key = "PaymentsStack",
            initialConfiguration = PaymentsConfig.List,
            handleBackButton = false,
            childFactory = ::createPaymentsChild
        )

    override fun selectTab(index: Int) {
        _selectedTab.value = index
    }

    override fun openScanner() {
        onOpenScanner()
    }

    // Фабрика дочерних компонентов для вкладки Home
    private fun createHomeChild(
        config: HomeConfig,
        componentContext: ComponentContext
    ): HomeChild =
        when (config) {
            HomeConfig.List ->
                HomeChild.List(
                    DefaultHomeListComponent(
                        componentContext = componentContext,
                        onOpenDetailsRequested = { id ->
                            homeNavigation.push(HomeConfig.Details(id = id))
                        }
                    )
                )

            is HomeConfig.Details ->
                HomeChild.Details(
                    DefaultHomeDetailsComponent(
                        componentContext = componentContext,
                        id = config.id,
                        onBackCallback = { homeNavigation.pop() }
                    )
                )
        }

    // Фабрика дочерних компонентов для вкладки Payments
    private fun createPaymentsChild(
        config: PaymentsConfig,
        componentContext: ComponentContext
    ): PaymentsChild =
        when (config) {
            PaymentsConfig.List ->
                PaymentsChild.List(
                    DefaultPaymentsListComponent(
                        componentContext = componentContext,
                        onOpenDetailsRequested = { id ->
                            paymentsNavigation.push(PaymentsConfig.Details(id = id))
                        }
                    )
                )

            is PaymentsConfig.Details ->
                PaymentsChild.Details(
                    DefaultPaymentsDetailsComponent(
                        componentContext = componentContext,
                        id = config.id,
                        onBackCallback = { paymentsNavigation.pop() }
                    )
                )
        }
}

// Конфигурации экранов внутри вкладок Home и Payments.
// Не сериализуем и не сохраняем в SavedState, поэтому можно оставить внутренними.
private sealed interface HomeConfig {
    data object List : HomeConfig
    data class Details(val id: Long) : HomeConfig
}

private sealed interface PaymentsConfig {
    data object List : PaymentsConfig
    data class Details(val id: Long) : PaymentsConfig
}
