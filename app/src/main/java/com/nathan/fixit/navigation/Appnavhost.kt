package com.nathan.fixit.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nathan.fixit.ui.theme.screens.homescreen.HomeScreen
import com.nathan.fixit.ui.theme.screens.loginscreen.LoginScreen
import com.nathan.fixit.ui.theme.screens.providerdetailssceen.ProviderDetailsScreen
import com.nathan.fixit.ui.theme.screens.providerlist.ProviderListScreen
import com.nathan.fixit.ui.theme.screens.services.ServicesScreen
import com.nathan.fixit.ui.theme.screens.registerscreen.RegisterScreen
import com.nathan.fixit.ui.theme.screens.splashscreen.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }
        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }
        composable(ROUTE_PROVIDERS) {
            ServicesScreen(navController)
        }
        composable(ROUTE_PROVIDER_LIST) {
            ProviderListScreen(navController)
        }
        composable(ROUTE_DETAILS) {
            ProviderDetailsScreen(navController)
        }
    }
}
