package gamez.elizalde.thecheezery.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import gamez.elizalde.thecheezery.R
import gamez.elizalde.thecheezery.domain.Product
import gamez.elizalde.thecheezery.ui.theme.Pinky
import gamez.elizalde.thecheezery.viewModel.ProductViewModel

@Composable
fun AddProductScreen(innerPadding: PaddingValues, viewModel: ProductViewModel) {
    var name by remember { mutableStateOf("") }
    var priceField by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
            .padding(15.dp)
    ) {
        Text(
            text = "Add a new product",
            color = Pinky,
            fontSize = 30.sp,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(30.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") }
        )
        OutlinedTextField(
            value = priceField,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { priceField = it },
            label = { Text("Price") },
            trailingIcon = {
                Image(
                    painter = painterResource(R.drawable.dolar),
                    contentDescription = "Dolar icon"
                )
            }
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") }
        )

        Spacer(Modifier.height(15.dp))

        ImagePicker()

        Button(
            content = { Text("Save product") },
            onClick = {
                viewModel.saveProduct(
                    Product(
                        name = name,
                        price = priceField.toFloatOrNull() ?: 0f,
                        image = "",
                        description = description
                    )
                )
            }
        )
    }
}

@Composable
fun ImagePicker() {
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    Column {
        Button(
            onClick = {
                launcher.launch("image/*")
            }) {
            Text("Select image")
        }

    }

    imageUri?.let {
        Image(
            painter = rememberAsyncImagePainter(it),
            contentDescription = null,
            modifier = Modifier.size(200.dp)
        )
    }
}
