package gamez.elizalde.thecheezery.data.database.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import gamez.elizalde.thecheezery.data.database.entity.ComboEntity
import gamez.elizalde.thecheezery.data.database.entity.ProductComboEntity
import gamez.elizalde.thecheezery.data.database.entity.ProductEntity

data class ComboWithProducts(

    @Embedded
    val combo: ComboEntity,

    @Relation(
        parentColumn = "idCombo",
        entityColumn = "idProduct",
        associateBy = Junction(
            value = ProductComboEntity::class,
            parentColumn = "idCombo",
            entityColumn = "idProduct"
        )
    )
    val products: List<ProductEntity>
)