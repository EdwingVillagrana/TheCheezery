package gamez.elizalde.thecheezery.viewModel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import gamez.elizalde.thecheezery.data.CombosDAO
import gamez.elizalde.thecheezery.domain.Combo
import gamez.elizalde.thecheezery.domain.ComboDetails

class ComboViewModel(
    private val dao: CombosDAO,
    private val context: Context
) : ViewModel() {

    var combosListState by mutableStateOf(listOf<ComboDetails>())
        private set

    init {
        getAllCombos()
    }

    fun saveCombo(
        name: String,
        price: Float,
        productIds: List<Int>
    ) {
        if (name.isBlank()) {
            Toast.makeText(context, "Escribe el nombre del combo", Toast.LENGTH_SHORT).show()
            return
        }

        if (productIds.isEmpty()) {
            Toast.makeText(context, "Selecciona al menos un producto", Toast.LENGTH_SHORT).show()
            return
        }

        val newCombo = dao.insertCombo(
            combo = Combo(
                name = name,
                price = price
            ),
            productIds = productIds
        )

        if (newCombo != -1L) {
            Toast.makeText(context, "Combo guardado", Toast.LENGTH_SHORT).show()
            getAllCombos()
        } else {
            Toast.makeText(context, "Hubo un error al guardar el combo", Toast.LENGTH_SHORT).show()
        }
    }

    fun getAllCombos() {
        combosListState = dao.getAllComboDetails()
    }
}