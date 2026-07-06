package gamez.elizalde.thecheezery.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import gamez.elizalde.thecheezery.data.database.dao.ComboDao
import gamez.elizalde.thecheezery.data.database.dao.ProductComboDao
import gamez.elizalde.thecheezery.data.database.dao.ProductDao
import gamez.elizalde.thecheezery.data.database.entity.ComboEntity
import gamez.elizalde.thecheezery.data.database.entity.ProductComboEntity
import gamez.elizalde.thecheezery.data.database.entity.ProductEntity

@Database(
    entities = [
        ProductEntity::class,
        ComboEntity::class,
        ProductComboEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao

    abstract fun comboDao(): ComboDao

    abstract fun productComboDao(): ProductComboDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cheezery.db"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}