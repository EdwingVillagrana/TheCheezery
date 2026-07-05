package gamez.elizalde.thecheezery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import gamez.elizalde.thecheezery.data.DatabaseHelper
import gamez.elizalde.thecheezery.data.ProductsDAO
import gamez.elizalde.thecheezery.ui.theme.TheCheezeryTheme
import gamez.elizalde.thecheezery.viewModel.ProductViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val helper = DatabaseHelper(context = this)
        val productsDAO = ProductsDAO(helper)
        val viewModelProducts = ProductViewModel(productsDAO, this)

        enableEdgeToEdge()
        setContent {
            TheCheezeryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Column(Modifier.padding(innerPadding)) {
                        //AddProductScreen(innerPadding, viewModelProducts)
                        //ShowProducts(viewModelProducts)
                    }

                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TheCheezeryTheme {
        Greeting("Android")
    }
}