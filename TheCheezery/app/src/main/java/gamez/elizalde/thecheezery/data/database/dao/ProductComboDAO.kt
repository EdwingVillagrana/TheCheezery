package gamez.elizalde.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import gamez.elizalde.thecheezery.data.database.entity.ProductComboEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductComboDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductsCombo(productsCombo: List<ProductComboEntity>)

    @Delete
    suspend fun deleteProductCombo(productCombo: ProductComboEntity)

    @Query("SELECT * FROM ProductsCombo")
    fun getAllProductsCombo(): Flow<List<ProductComboEntity>>

    @Query("SELECT * FROM ProductsCombo WHERE idCombo = :comboId")
    fun getProductsComboByComboId(comboId: Int): Flow<List<ProductComboEntity>>

    @Query("DELETE FROM ProductsCombo WHERE idCombo = :comboId")
    suspend fun deleteProductsFromCombo(comboId: Int)
}