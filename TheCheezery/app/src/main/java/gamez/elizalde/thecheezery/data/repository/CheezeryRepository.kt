package gamez.elizalde.thecheezery.data.repository

import gamez.elizalde.thecheezery.data.database.dao.ComboDao
import gamez.elizalde.thecheezery.data.database.dao.ProductComboDao
import gamez.elizalde.thecheezery.data.database.dao.ProductDao
import gamez.elizalde.thecheezery.data.database.entity.ComboEntity
import gamez.elizalde.thecheezery.data.database.entity.ProductComboEntity
import gamez.elizalde.thecheezery.data.database.entity.ProductEntity
import gamez.elizalde.thecheezery.data.database.relation.ComboWithProducts
import kotlinx.coroutines.flow.Flow

class CheezeryRepository(
    private val productDao: ProductDao,
    private val comboDao: ComboDao,
    private val productComboDao: ProductComboDao
) {

    // Productos
    fun getAllProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    fun searchProducts(name: String): Flow<List<ProductEntity>> {
        return productDao.searchProducts(name)
    }

    suspend fun getProductById(productId: Int): ProductEntity? {
        return productDao.getProductById(productId)
    }

    suspend fun insertProduct(product: ProductEntity): Long {
        return productDao.insertProduct(product)
    }

    suspend fun insertProducts(products: List<ProductEntity>) {
        productDao.insertProducts(products)
    }

    suspend fun updateProduct(product: ProductEntity) {
        productDao.updateProduct(product)
    }

    suspend fun deleteProduct(product: ProductEntity) {
        productDao.deleteProduct(product)
    }

    // Combos
    fun getAllCombos(): Flow<List<ComboEntity>> {
        return comboDao.getAllCombos()
    }

    fun getCombosWithProducts(): Flow<List<ComboWithProducts>> {
        return comboDao.getCombosWithProducts()
    }

    suspend fun getComboById(comboId: Int): ComboEntity? {
        return comboDao.getComboById(comboId)
    }

    suspend fun getComboWithProductsById(comboId: Int): ComboWithProducts? {
        return comboDao.getComboWithProductsById(comboId)
    }

    suspend fun insertCombo(combo: ComboEntity): Long {
        return comboDao.insertCombo(combo)
    }

    suspend fun insertCombos(combos: List<ComboEntity>) {
        comboDao.insertCombos(combos)
    }

    suspend fun updateCombo(combo: ComboEntity) {
        comboDao.updateCombo(combo)
    }

    suspend fun deleteCombo(combo: ComboEntity) {
        comboDao.deleteCombo(combo)
    }

    // Relación ProductsCombo
    fun getAllProductsCombo(): Flow<List<ProductComboEntity>> {
        return productComboDao.getAllProductsCombo()
    }

    fun getProductsComboByComboId(comboId: Int): Flow<List<ProductComboEntity>> {
        return productComboDao.getProductsComboByComboId(comboId)
    }

    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long {
        return productComboDao.insertProductCombo(productCombo)
    }

    suspend fun insertProductsCombo(productsCombo: List<ProductComboEntity>) {
        productComboDao.insertProductsCombo(productsCombo)
    }

    suspend fun deleteProductCombo(productCombo: ProductComboEntity) {
        productComboDao.deleteProductCombo(productCombo)
    }

    suspend fun deleteProductsFromCombo(comboId: Int) {
        productComboDao.deleteProductsFromCombo(comboId)
    }

    // Función útil para guardar un combo con productos
    suspend fun insertComboWithProducts(
        combo: ComboEntity,
        productIds: List<Int>
    ): Long {
        val comboId = comboDao.insertCombo(combo)

        if (comboId != -1L) {
            val relations = productIds.map { productId ->
                ProductComboEntity(
                    productId = productId,
                    comboId = comboId.toInt()
                )
            }

            productComboDao.insertProductsCombo(relations)
        }

        return comboId
    }
}