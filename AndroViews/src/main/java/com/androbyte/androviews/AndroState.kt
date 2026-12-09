package com.androbyte.androviews

class AndroState<T>(initialValue: T) {

    // İç içe lambda yerine liste tutuyoruz (StackOverflow ve Memory Leak engellendi)
    private val listeners = mutableListOf<() -> Unit>()

    var value: T = initialValue
        set(newValue) {
            if (field != newValue) {
                field = newValue
                // Değer değiştiğinde tüm dinleyicileri sırayla tetikle
                listeners.toList().forEach { it() }
            }
        }

    private fun addListener(unit: () -> Unit) {
        listeners.add(unit)
    }

    fun use( useFun: (T) -> Unit ) { useFun(value);addListener { useFun(value) } }
}

// Yardımcı yapıcı fonksiyon
fun <T> androStateOf(initialValue: T) = AndroState(initialValue)