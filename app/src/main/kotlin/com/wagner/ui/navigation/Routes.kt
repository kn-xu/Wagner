package com.wagner.ui.navigation

object Routes {
    const val Library = "library"
    const val Reader = "reader/{bookId}"
    const val Settings = "settings"

    fun reader(bookId: String) = "reader/$bookId"
}
