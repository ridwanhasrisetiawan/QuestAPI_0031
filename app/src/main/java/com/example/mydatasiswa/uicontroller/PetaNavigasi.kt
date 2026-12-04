package com.example.mydatasiswa.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.mydatasiswa.route.DestinasiEntry
import com.example.mydatasiswa.route.DestinasiHome
import com.example.mydatasiswa.route.DestinasiEdit
import com.example.mydatasiswa.route.DestinasiDetail
import com.example.mydatasiswa.view.EntrySiswaScreen
import com.example.mydatasiswa.view.EditSiswaScreen
import com.example.mydatasiswa.view.HomeScreen
import com.example.mydatasiswa.view.DetailSiswaScreen

@Composable
fun DataSiswaApp(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier){
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(navController = navController, startDestination = DestinasiHome.route, modifier = modifier ){
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = { id -> navController.navigate("${DestinasiDetail.route}/$id") }
            )
        }
        composable(DestinasiEntry.route){
            EntrySiswaScreen(navigateBack = { navController.popBackStack() })
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArgs) { type = NavType.IntType })
        ) {
            DetailSiswaScreen(
                navigateBack = { navController.popBackStack() },
                navigateToEditItem = { id -> navController.navigate("edit_entry/$id") }
            )
        }
        composable(
            route = DestinasiEdit.route,
            arguments = listOf(navArgument(DestinasiEdit.ARG_ID) { type = NavType.IntType })
        ) { backStackEntry ->
            EditSiswaScreen(
                siswaId = backStackEntry.arguments?.getInt(DestinasiEdit.ARG_ID) ?: 0,
                navigateBack = { navController.popBackStack() }
            )
        }
    }
}
