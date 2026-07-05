package gamez.elizalde.thecheezery.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gamez.elizalde.thecheezery.R
import gamez.elizalde.thecheezery.domain.Product
import gamez.elizalde.thecheezery.ui.theme.Pinky
import gamez.elizalde.thecheezery.viewModel.ProductViewModel

@Composable
fun ShowProducts(
    viewModel: ProductViewModel,
    title: String = "Products"
) {
    Column(
        modifier = Modifier.padding(15.dp)
    ) {
        Text(
            text = title,
            color = Pinky,
            fontSize = 30.sp,
            modifier = Modifier.fillMaxWidth()
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(top = 20.dp)
        ) {
            items(viewModel.productsListState) { product ->
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ProductItem(product: Product) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.muffin),
            contentDescription = "muffin"
        )

        Column(
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("${product.name}")
            Text("${product.description}")
        }

        Text("$${product.price}")
    }
}