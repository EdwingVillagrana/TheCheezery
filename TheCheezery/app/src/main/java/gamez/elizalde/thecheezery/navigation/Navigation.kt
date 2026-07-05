package gamez.elizalde.thecheezery.navigation

import android.net.Uri
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import gamez.elizalde.thecheezery.screens.AddProductScreen
import gamez.elizalde.thecheezery.screens.MenuScreen
import gamez.elizalde.thecheezery.screens.ShowProducts
import gamez.elizalde.thecheezery.screens.WelcomeScreen
import gamez.elizalde.thecheezery.screens.CombosScreen
import gamez.elizalde.thecheezery.viewModel.ComboViewModel
import gamez.elizalde.thecheezery.viewModel.ProductViewModel

@Composable
fun AppNavigation(
    innerPadding: PaddingValues,
    productViewModel: ProductViewModel,
    comboViewModel: ComboViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME,
        modifier = Modifier.padding(innerPadding)
    ) {

        composable(Routes.WELCOME) {
            WelcomeScreen(
                onGetStartedClick = {
                    navController.navigate(Routes.MENU) {
                        popUpTo(Routes.WELCOME) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.MENU) {
            MenuScreen(
                onHotDrinksClick = {
                    navController.navigate(
                        Routes.showProductsByType("Hot drinks")
                    )
                },
                onColdDrinksClick = {
                    navController.navigate(
                        Routes.showProductsByType("Cold drinks")
                    )
                },
                onSaltiesClick = {
                    navController.navigate(
                        Routes.showProductsByType("Salties")
                    )
                },
                onSweetsClick = {
                    navController.navigate(
                        Routes.showProductsByType("Sweets")
                    )
                },
                onCombosClick = {
                    navController.navigate(Routes.COMBOS)
                },
                onAddProductClick = {
                    navController.navigate(Routes.ADD_PRODUCT)
                }
            )
        }

        composable(Routes.ADD_PRODUCT) {
            AddProductScreen(
                innerPadding = PaddingValues(0.dp),
                viewModel = productViewModel
            )
        }

        composable(Routes.SHOW_PRODUCTS) {
            ShowProducts(
                viewModel = productViewModel,
                title = "Products"
            )
        }

        composable(
            route = Routes.SHOW_PRODUCTS_BY_TYPE,
            arguments = listOf(
                navArgument(Routes.PRODUCT_TYPE_ARGUMENT) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val productType = backStackEntry.arguments
                ?.getString(Routes.PRODUCT_TYPE_ARGUMENT)
                ?.let { Uri.decode(it) }
                ?: "Products"

            ShowProducts(
                viewModel = productViewModel,
                title = productType
            )
        }

        composable(Routes.COMBOS) {
            CombosScreen(
                comboViewModel = comboViewModel,
                productViewModel = productViewModel
            )
        }
    }
}