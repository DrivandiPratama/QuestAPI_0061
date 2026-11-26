package com.example.myapplication.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.uicontroller.route.DestinasiHome
import com.example.myapplication.uicontroller.route.DestinasiEntry
import com.example.myapplication.uicontroller.view.HalamanHome
import com.example.myapplication.uicontroller.view.HalamanEntry

@Composable
fun DataSiswaApp(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    HostNavigasi(
        navController = navController,
        modifier = modifier
    )
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {

        composable(DestinasiHome.route) {
            HalamanHome(
                navigateToItemEntry = {
                    navController.navigate(DestinasiEntry.route)
                }
            )
        }

        composable(DestinasiEntry.route) {
            HalamanEntry(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}