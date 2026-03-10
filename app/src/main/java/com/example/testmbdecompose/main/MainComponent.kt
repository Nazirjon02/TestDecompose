package com.example.testmbdecompose.main

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value

/**
 * Интерфейс главного экрана (после логина и PIN).
 * Номер телефона передан с экрана PIN для отображения.
 *
 * Главное отличие Decompose-версии от Nav3: у каждой вкладки (Home и Payments)
 * свой независимый back stack (homeStack и paymentsStack).
 */
interface MainComponent {
    /** Номер телефона, с которым вошли (передан через конфигурацию навигации). */
    val phoneNumber: String

    /** Индекс выбранной вкладки (0–3). Сканер — отдельная кнопка, не вкладка. */
    val selectedTab: Value<Int>

    /** Независимый стек навигации для вкладки Home. */
    val homeStack: Value<ChildStack<*, HomeChild>>

    /** Независимый стек навигации для вкладки Payments. */
    val paymentsStack: Value<ChildStack<*, PaymentsChild>>

    fun selectTab(index: Int)
    fun openScanner()
}

/**
 * Дочерние экраны внутри вкладки Home.
 */
sealed class HomeChild {
    data class List(val component: HomeListComponent) : HomeChild()
    data class Details(val component: HomeDetailsComponent) : HomeChild()
}

/**
 * Дочерние экраны внутри вкладки Payments.
 */
sealed class PaymentsChild {
    data class List(val component: PaymentsListComponent) : PaymentsChild()
    data class Details(val component: PaymentsDetailsComponent) : PaymentsChild()
}

/**
 * Логика списка в Home-вкладке.
 * Навигация в детали реализуется через onOpenDetails(id).
 */
interface HomeListComponent {
    fun onOpenDetails(id: Long)
}

/**
 * Логика экрана деталей в Home-вкладке.
 */
interface HomeDetailsComponent {
    val id: Long
    fun onBack()
}

/**
 * Логика списка в Payments-вкладке.
 */
interface PaymentsListComponent {
    fun onOpenDetails(id: Long)
}

/**
 * Логика экрана деталей в Payments-вкладке.
 */
interface PaymentsDetailsComponent {
    val id: Long
    fun onBack()
}
