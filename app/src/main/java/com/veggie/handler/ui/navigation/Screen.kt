package com.veggie.handler.ui.navigation

sealed class Screen(val route: String) {
    object Stock : Screen("stock")
    object Customers : Screen("customers")
}