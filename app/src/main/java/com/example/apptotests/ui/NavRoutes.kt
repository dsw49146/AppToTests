package com.example.apptotests.ui

sealed class Route(val path: String) {
    data object Home : Route("home")
    data object Add : Route("add")
    data object List : Route("list")
    data object Delete : Route("delete")
}