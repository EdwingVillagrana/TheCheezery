package gamez.elizalde.thecheezery.data

import android.content.ContentValues
import gamez.elizalde.thecheezery.data.CheezeryContract.CombosEntry
import gamez.elizalde.thecheezery.data.CheezeryContract.ProductsComboEntry
import gamez.elizalde.thecheezery.data.CheezeryContract.ProductsEntry
import gamez.elizalde.thecheezery.domain.Combo
import gamez.elizalde.thecheezery.domain.ComboDetails
import gamez.elizalde.thecheezery.domain.Product

class CombosDAO(private val dbHelper: DatabaseHelper) {

    fun insertCombo(combo: Combo, productIds: List<Int>): Long {
        val db = dbHelper.writableDatabase

        var comboId = -1L

        db.beginTransaction()

        try {
            val comboValues = ContentValues().apply {
                put(CombosEntry.COLUMN_NAME, combo.name)
                put(CombosEntry.COLUMN_PRICE, combo.price)
            }

            comboId = db.insert(
                CombosEntry.TABLE_NAME,
                null,
                comboValues
            )

            if (comboId != -1L) {
                productIds.forEach { productId ->
                    val productComboValues = ContentValues().apply {
                        put(ProductsComboEntry.COLUMN_PRODUCT_ID, productId)
                        put(ProductsComboEntry.COLUMN_COMBO_ID, comboId.toInt())
                    }

                    db.insert(
                        ProductsComboEntry.TABLE_NAME,
                        null,
                        productComboValues
                    )
                }
            }

            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }

        return comboId
    }

    fun getAllCombos(): List<Combo> {
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            CombosEntry.TABLE_NAME,
            arrayOf(
                CombosEntry.COLUMN_ID,
                CombosEntry.COLUMN_NAME,
                CombosEntry.COLUMN_PRICE
            ),
            null,
            null,
            null,
            null,
            null
        )

        val combos = mutableListOf<Combo>()

        cursor.use {
            while (it.moveToNext()) {
                val id = it.getInt(
                    it.getColumnIndexOrThrow(CombosEntry.COLUMN_ID)
                )

                val name = it.getString(
                    it.getColumnIndexOrThrow(CombosEntry.COLUMN_NAME)
                )

                val price = it.getFloat(
                    it.getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE)
                )

                combos.add(
                    Combo(
                        id = id,
                        name = name,
                        price = price
                    )
                )
            }
        }

        return combos
    }

    fun getComboDetails(comboId: Int): ComboDetails? {
        val combo = getComboById(comboId) ?: return null
        val products = getProductsByComboId(comboId)

        return ComboDetails(
            combo = combo,
            products = products
        )
    }

    fun getAllComboDetails(): List<ComboDetails> {
        return getAllCombos().mapNotNull { combo ->
            getComboDetails(combo.id)
        }
    }

    private fun getComboById(comboId: Int): Combo? {
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            CombosEntry.TABLE_NAME,
            arrayOf(
                CombosEntry.COLUMN_ID,
                CombosEntry.COLUMN_NAME,
                CombosEntry.COLUMN_PRICE
            ),
            "${CombosEntry.COLUMN_ID} = ?",
            arrayOf(comboId.toString()),
            null,
            null,
            null
        )

        return cursor.use {
            if (it.moveToFirst()) {
                val id = it.getInt(
                    it.getColumnIndexOrThrow(CombosEntry.COLUMN_ID)
                )

                val name = it.getString(
                    it.getColumnIndexOrThrow(CombosEntry.COLUMN_NAME)
                )

                val price = it.getFloat(
                    it.getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE)
                )

                Combo(
                    id = id,
                    name = name,
                    price = price
                )
            } else {
                null
            }
        }
    }

    private fun getProductsByComboId(comboId: Int): List<Product> {
        val db = dbHelper.readableDatabase

        val query = """
            SELECT 
                p.${ProductsEntry.COLUMN_ID},
                p.${ProductsEntry.COLUMN_NAME},
                p.${ProductsEntry.COLUMN_PRICE},
                p.${ProductsEntry.COLUMN_IMAGE},
                p.${ProductsEntry.COLUMN_DESCRIPTION}
            FROM ${ProductsEntry.TABLE_NAME} p
            INNER JOIN ${ProductsComboEntry.TABLE_NAME} pc
                ON p.${ProductsEntry.COLUMN_ID} = pc.${ProductsComboEntry.COLUMN_PRODUCT_ID}
            WHERE pc.${ProductsComboEntry.COLUMN_COMBO_ID} = ?
        """.trimIndent()

        val cursor = db.rawQuery(
            query,
            arrayOf(comboId.toString())
        )

        val products = mutableListOf<Product>()

        cursor.use {
            while (it.moveToNext()) {
                val id = it.getInt(
                    it.getColumnIndexOrThrow(ProductsEntry.COLUMN_ID)
                )

                val name = it.getString(
                    it.getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME)
                )

                val price = it.getFloat(
                    it.getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE)
                )

                val image = it.getString(
                    it.getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE)
                )

                val description = it.getString(
                    it.getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION)
                )

                products.add(
                    Product(
                        id = id,
                        name = name,
                        price = price,
                        image = image,
                        description = description
                    )
                )
            }
        }

        return products
    }
}