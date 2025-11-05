package com.terragonlabs.familytree.presentation.common.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Tree : Screen("tree")
    object TreeWithPerson : Screen("tree/{personId}") {
        fun createRoute(personId: String) = "tree/$personId"
    }
    object Person : Screen("person/{personId}") {
        fun createRoute(personId: String) = "person/$personId"
    }
    object AddPerson : Screen("add_person")
    object EditPerson : Screen("edit_person/{personId}") {
        fun createRoute(personId: String) = "edit_person/$personId"
    }
    object Photos : Screen("photos")
    object PhotoDetail : Screen("photo/{photoId}") {
        fun createRoute(photoId: String) = "photo/$photoId"
    }
    object Search : Screen("search")
    object Timeline : Screen("timeline")
    object Map : Screen("map")
    object Settings : Screen("settings")
}
