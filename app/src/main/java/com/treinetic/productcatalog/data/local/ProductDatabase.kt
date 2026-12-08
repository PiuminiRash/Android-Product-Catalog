package com.treinetic.productcatalog.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ProductEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class ProductDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao

    companion object {
        fun create(context: Context): ProductDatabase =
            Room.databaseBuilder(context, ProductDatabase::class.java, "product_catalog.db").build()
    }
}
