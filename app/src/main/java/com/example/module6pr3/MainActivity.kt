package com.example.module6pr3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module6pr3.presentation.AppLaunchState
import com.example.module6pr3.presentation.AppViewModel
import com.example.module6pr3.presentation.AppViewModelFactory
import com.example.module6pr3.presentation.components.LoadingContent
import com.example.module6pr3.presentation.login.LoginScreen
import com.example.module6pr3.presentation.login.LoginViewModel
import com.example.module6pr3.presentation.login.LoginViewModelFactory
import com.example.module6pr3.presentation.users.UserDetailScreen
import com.example.module6pr3.presentation.users.UserDetailViewModel
import com.example.module6pr3.presentation.users.UserDetailViewModelFactory
import com.example.module6pr3.presentation.users.UsersListScreen
import com.example.module6pr3.presentation.users.UsersListViewModel
import com.example.module6pr3.presentation.users.UsersListViewModelFactory
import com.example.module6pr3.ui.theme.Module6pr3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module6pr3Theme {
                Module6Pr3App()
            }
        }
    }
}

@Composable
private fun Module6Pr3App() {
    val appContainer = (LocalContext.current.applicationContext as Module6Pr3Application).appContainer
    val appViewModel: AppViewModel = viewModel(
        factory = AppViewModelFactory(appContainer.getSavedTokenUseCase)
    )
    val launchState by appViewModel.state.collectAsState()

    when (launchState) {
        AppLaunchState.Loading -> LoadingContent()
        AppLaunchState.Authorized -> AppNavHost(appContainer, Routes.Users)
        AppLaunchState.Unauthorized -> AppNavHost(appContainer, Routes.Login)
    }
}

@Composable
private fun AppNavHost(
    appContainer: AppContainer,
    startDestination: String
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.Login) {
            val loginViewModel: LoginViewModel = viewModel(
                factory = LoginViewModelFactory(appContainer.loginUseCase)
            )
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.Users) {
                        popUpTo(Routes.Login) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.Users) {
            val usersViewModel: UsersListViewModel = viewModel(
                factory = UsersListViewModelFactory(appContainer.getUsersUseCase)
            )
            UsersListScreen(
                viewModel = usersViewModel,
                onUserClick = { userId ->
                    navController.navigate(Routes.userDetails(userId))
                }
            )
        }

        composable(
            route = Routes.UserDetail,
            arguments = listOf(navArgument("userId") { type = NavType.IntType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: return@composable
            val detailViewModel: UserDetailViewModel = viewModel(
                factory = UserDetailViewModelFactory(
                    userId = userId,
                    getUserDetailUseCase = appContainer.getUserDetailUseCase,
                    logoutUseCase = appContainer.logoutUseCase
                )
            )
            UserDetailScreen(
                viewModel = detailViewModel,
                onBack = { navController.popBackStack() },
                onLoggedOut = {
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Users) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

private object Routes {
    const val Login = "login"
    const val Users = "users"
    const val UserDetail = "user/{userId}"

    fun userDetails(userId: Int): String = "user/$userId"
}
