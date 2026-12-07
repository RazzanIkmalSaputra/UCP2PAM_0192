package com.example.ucp2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ucp2.ui.screen.DetailHewanScreen
import com.example.ucp2.ui.screen.EditHewanScreen
import com.example.ucp2.ui.screen.HomeScreen
import com.example.ucp2.ui.screen.LoginScreen
import com.example.ucp2.ui.screen.RegisterScreen
import com.example.ucp2.ui.screen.TambahHewanScreen
import com.example.ucp2.viewmodel.AuthViewModel
import com.example.ucp2.viewmodel.HewanViewModel
import com.example.ucp2.viewmodel.TernakViewModelFactory

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val TAMBAH = "tambah"
    const val DETAIL = "detail/{hewanId}"
    const val EDIT = "edit/{hewanId}"

    fun detailRoute(id: Int) = "detail/$id"
    fun editRoute(id: Int) = "edit/$id"
}

@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val factory = TernakViewModelFactory(context)
    val authViewModel: AuthViewModel = viewModel(factory = factory)
    val hewanViewModel: HewanViewModel = viewModel(factory = factory)
    val navController = rememberNavController()

    val startDestination = if (authViewModel.isLoggedIn()) Routes.HOME else Routes.LOGIN

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Routes.REGISTER)
                }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                authViewModel = authViewModel,
                onRegisterSuccess = {
                    navController.popBackStack()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                username = authViewModel.getUsername(),
                hewanViewModel = hewanViewModel,
                onNavigateToTambah = {
                    navController.navigate(Routes.TAMBAH)
                },
                onNavigateToDetail = { id ->
                    navController.navigate(Routes.detailRoute(id))
                },
                onNavigateToEdit = { id ->
                    navController.navigate(Routes.editRoute(id))
                },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.TAMBAH) {
            TambahHewanScreen(
                hewanViewModel = hewanViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("hewanId") { type = NavType.IntType })
        ) { backStackEntry ->
            val hewanId = backStackEntry.arguments?.getInt("hewanId") ?: 0
            DetailHewanScreen(
                hewanId = hewanId,
                hewanViewModel = hewanViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToEdit = { id ->
                    navController.navigate(Routes.editRoute(id))
                }
            )
        }

        composable(
            route = Routes.EDIT,
            arguments = listOf(navArgument("hewanId") { type = NavType.IntType })
        ) { backStackEntry ->
            val hewanId = backStackEntry.arguments?.getInt("hewanId") ?: 0
            EditHewanScreen(
                hewanId = hewanId,
                hewanViewModel = hewanViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}