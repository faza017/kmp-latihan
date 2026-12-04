package com.example.laporkampus.navigasi

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import kotlinx.serialization.Serializable

@Serializable
data object RuteDaftar

@Serializable
data class RuteDetail(val id: String)

@Serializable
data object RuteForm

@Serializable
data object RutePeta

@Serializable
data object RuteAsisten

@Serializable
data object RuteProfil

fun pindahTab(navController: NavHostController, tujuan: Any) {
    navController.navigate(tujuan) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
