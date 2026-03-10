package com.example.testmbdecompose.scanner

import com.arkivanov.decompose.ComponentContext

/**
 * Реализация [ScannerComponent]. Просто пробрасывает onBack в колбэк, переданный из AppComponent
 * (там будет navigation.pop()).
 */
class DefaultScannerComponent(
    componentContext: ComponentContext,
    private val onBack: () -> Unit
) : ScannerComponent, ComponentContext by componentContext {

    override fun onBack() {
        onBack()
    }
}
