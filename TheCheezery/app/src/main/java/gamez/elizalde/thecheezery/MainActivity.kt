package gamez.elizalde.thecheezery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import gamez.elizalde.thecheezery.data.DatabaseHelper
import gamez.elizalde.thecheezery.data.ProductsDAO
import gamez.elizalde.thecheezery.navigation.AppNavigation
import gamez.elizalde.thecheezery.ui.theme.TheCheezeryTheme
import gamez.elizalde.thecheezery.viewModel.ProductViewModel
import gamez.elizalde.thecheezery.data.CombosDAO
import gamez.elizalde.thecheezery.viewModel.ComboViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val helper = DatabaseHelper(context = this)
        val productsDAO = ProductsDAO(helper)
        val combosDAO = CombosDAO(helper)
        val viewModelCombos = ComboViewModel(combosDAO, this)
        val viewModelProducts = ProductViewModel(productsDAO, this)

        enableEdgeToEdge()

        setContent {
            TheCheezeryTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    AppNavigation(
                        innerPadding = innerPadding,
                        productViewModel = viewModelProducts,
                        comboViewModel = viewModelCombos
                    )

                }
            }
        }
    }
}