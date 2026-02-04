package com.example.control


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.runtime.collectAsState

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val salleViewModel: SalleViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "salle_list"
    ) {
        composable("salle_list") {
            SalleListScreen(
                viewModel = salleViewModel,
                onAddSalle = {
                    navController.navigate("salle_detail")
                },
                onEditSalle = { salle ->
                    navController.navigate("salle_detail/${salle.id}")
                }
            )
        }

        composable(
            route = "salle_detail/{salleId}",
            arguments = listOf(
                navArgument("salleId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val salleId = backStackEntry.arguments?.getInt("salleId") ?: -1
            val salle = if (salleId != -1) {
                salleViewModel.salles.collectAsState().value.find { it.id == salleId }
            } else null

            SalleDetailScreen(
                viewModel = salleViewModel,
                salle = salle,
                onBack = { navController.navigateUp() }
            )
        }

        composable("salle_detail") {
            SalleDetailScreen(
                viewModel = salleViewModel,
                salle = null,
                onBack = { navController.navigateUp() }
            )
        }
    }
}