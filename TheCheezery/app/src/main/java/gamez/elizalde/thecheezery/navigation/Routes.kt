package gamez.elizalde.thecheezery.navigation

import android.net.Uri

object Routes {

    const val WELCOME = "welcome"
    const val MENU = "menu"
    const val ADD_PRODUCT = "add_product"
    const val SHOW_PRODUCTS = "show_products"
    const val COMBOS = "combos"

    const val PRODUCT_TYPE_ARGUMENT = "productType"

    const val SHOW_PRODUCTS_BY_TYPE = "$SHOW_PRODUCTS/{$PRODUCT_TYPE_ARGUMENT}"

    fun showProductsByType(productType: String): String {
        return "$SHOW_PRODUCTS/${Uri.encode(productType)}"
    }
}