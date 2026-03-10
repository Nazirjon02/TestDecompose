package com.example.testmbdecompose.root

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.router.stack.replaceCurrent
import com.arkivanov.decompose.value.Value
import com.example.testmbdecompose.login.DefaultLoginComponent
import com.example.testmbdecompose.login.LoginComponent
import com.example.testmbdecompose.main.DefaultMainComponent
import com.example.testmbdecompose.main.MainComponent
import com.example.testmbdecompose.pincode.DefaultPinCodeComponent
import com.example.testmbdecompose.pincode.PinCodeComponent
import com.example.testmbdecompose.scanner.DefaultScannerComponent
import com.example.testmbdecompose.scanner.ScannerComponent
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer

/**
 * Корневой компонент приложения (Decompose).
 *
 * Отвечает за навигацию по экранам: Логин → PIN → Главная, плюс экран Сканера поверх главной.
 * Состояние навигации хранится в стеке (Child Stack); UI подписывается на childStack и рисует
 * текущий экран в [AppContent].
 */
interface AppComponent {
    /**
     * Наблюдаемый стек экранов. Тип Value<> даёт возможность подписаться из Compose
     * через subscribeAsState() и перерисовывать UI при смене экрана.
     */
    val childStack: Value<ChildStack<*, Child>>

    /**
     * Закрытая иерархия «детей» — каждый вариант экрана с его компонентом логики.
     * UI в AppContent по типу child выбирает, какой экран показать.
     */
    sealed class Child {
        data class Login(val component: LoginComponent) : Child()
        data class PinCode(val component: PinCodeComponent) : Child()
        data class Main(val component: MainComponent) : Child()
        data class Scanner(val component: ScannerComponent) : Child()
    }
}

/**
 * Конфигурации экранов для стека навигации.
 * Должны быть @Serializable, чтобы Decompose мог сохранять/восстанавливать стек
 * (например, при повороте экрана или убийстве процесса).
 */
@Serializable
sealed interface Config {
    @Serializable data object Login : Config
    /** Конфигурация экрана PIN с переданным с логина номером телефона. */
    @Serializable data class PinCode(val phoneNumber: String) : Config
    /** Конфигурация главного экрана с номером (передаётся с PIN). */
    @Serializable data class Main(val phoneNumber: String) : Config
    @Serializable data object Scanner : Config
}

/**
 * Реализация корневого компонента.
 *
 * - navigation — источник событий навигации (push, pop, replaceCurrent).
 * - childStack создаётся один раз; при смене конфигурации через navigation
 *   Decompose пересоздаёт/уничтожает дочерние компоненты через createChild.
 */
class DefaultAppComponent(
    componentContext: ComponentContext
) : AppComponent, ComponentContext by componentContext {

    /** Источник команд навигации: push (добавить экран), pop (вернуться), replaceCurrent (заменить текущий). */
    private val navigation = StackNavigation<Config>()

    /**
     * Инициализация стека навигации.
     * - source: куда отправлять команды навигации.
     * - serializer: для сохранения стека (Config) в SavedState.
     * - initialConfiguration: первый экран при запуске — Логин.
     * - handleBackButton: системная кнопка «Назад» будет вызывать pop.
     * - childFactory: по конфигурации создаём нужный дочерний компонент (см. createChild).
     */
    override val childStack: Value<ChildStack<Config, AppComponent.Child>> =
        childStack(
            source = navigation,
            serializer = serializer<Config>(),
            initialConfiguration = Config.Login,
            handleBackButton = true,
            childFactory = ::createChild
        )

    /**
     * Фабрика дочерних компонентов. Вызывается Decompose при появлении новой конфигурации в стеке.
     * Для каждого типа Config создаём соответствующий Child с его компонентом и колбэками навигации.
     */
    private fun createChild(config: Config, componentContext: ComponentContext): AppComponent.Child =
        when (config) {
            is Config.Login ->
                AppComponent.Child.Login(
                    DefaultLoginComponent(
                        componentContext = componentContext,
                        onLoginSuccess = { phone -> navigation.replaceCurrent(Config.PinCode(phoneNumber = phone)) }
                    )
                )
            is Config.PinCode ->
                AppComponent.Child.PinCode(
                    DefaultPinCodeComponent(
                        componentContext = componentContext,
                        phoneNumber = config.phoneNumber,
                        onPinSuccess = { navigation.replaceCurrent(Config.Main(phoneNumber = config.phoneNumber)) }
                    )
                )
            is Config.Main ->
                AppComponent.Child.Main(
                    DefaultMainComponent(
                        componentContext = componentContext,
                        phoneNumber = config.phoneNumber,
                        onOpenScanner = { navigation.push(Config.Scanner) }
                    )
                )
            is Config.Scanner ->
                AppComponent.Child.Scanner(
                    DefaultScannerComponent(
                        componentContext = componentContext,
                        onBack = { navigation.pop() }
                    )
                )
        }
}
