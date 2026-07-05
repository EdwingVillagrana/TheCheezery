package gamez.elizalde.thecheezery.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gamez.elizalde.thecheezery.domain.ComboDetails
import gamez.elizalde.thecheezery.domain.Product
import gamez.elizalde.thecheezery.ui.theme.Dusty_white
import gamez.elizalde.thecheezery.ui.theme.Pinky
import gamez.elizalde.thecheezery.viewModel.ComboViewModel
import gamez.elizalde.thecheezery.viewModel.ProductViewModel

@Composable
fun CombosScreen(
    comboViewModel: ComboViewModel,
    productViewModel: ProductViewModel
) {
    var comboName by remember { mutableStateOf("") }
    var comboPrice by remember { mutableStateOf("") }
    val selectedProductIds = remember { mutableStateListOf<Int>() }

    val products = productViewModel.productsListState
    val combos = comboViewModel.combosListState

    val canSaveCombo =
        comboName.isNotBlank() &&
                comboPrice.toFloatOrNull() != null &&
                selectedProductIds.isNotEmpty()

    Column(
        modifier = Modifier
            .background(Dusty_white)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Add combo",
            color = Pinky,
            fontSize = 30.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = comboName,
            onValueChange = { comboName = it },
            label = { Text("Combo name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = comboPrice,
            onValueChange = { comboPrice = it },
            label = { Text("Combo price") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Select products",
            color = Pinky,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (products.isEmpty()) {
            Text(
                text = "No hay productos todavía. Primero agrega productos desde Add new product."
            )
        } else {
            products.forEach { product ->
                ProductCheckItem(
                    product = product,
                    isChecked = selectedProductIds.contains(product.id),
                    onCheckedChange = { checked ->
                        if (checked) {
                            selectedProductIds.add(product.id)
                        } else {
                            selectedProductIds.remove(product.id)
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            enabled = canSaveCombo,
            onClick = {
                comboViewModel.saveCombo(
                    name = comboName,
                    price = comboPrice.toFloatOrNull() ?: 0f,
                    productIds = selectedProductIds.toList()
                )

                comboName = ""
                comboPrice = ""
                selectedProductIds.clear()
            },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Save combo")
        }

        Spacer(modifier = Modifier.height(30.dp))

        Divider()

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Saved combos",
            color = Pinky,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (combos.isEmpty()) {
            Text("No hay combos guardados.")
        } else {
            combos.forEach { comboDetails ->
                ComboItem(comboDetails)
            }
        }
    }
}

@Composable
fun ProductCheckItem(
    product: Product,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = isChecked,
            onCheckedChange = onCheckedChange
        )

        Column {
            Text(text = product.name)
            Text(text = "$${product.price}")
        }
    }
}

@Composable
fun ComboItem(comboDetails: ComboDetails) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = comboDetails.combo.name,
                fontSize = 20.sp
            )

            Text(
                text = "Price: $${comboDetails.combo.price}"
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Products:"
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                comboDetails.products.forEach { product ->
                    Text(text = "- ${product.name}")
                }
            }
        }
    }
}