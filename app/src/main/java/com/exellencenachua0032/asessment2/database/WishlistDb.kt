package com.exellencenachua0032.asessment2.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.exellencenachua0032.asessment2.model.WishlistItem

@Database(entities = [WishlistItem::class], version = 1)
abstract class WishlistDb : RoomDatabase() {
    abstract fun dao(): WishlistDao

    companion object {
        @Volatile
        private var INSTANCE: WishlistDb? = null

        fun getInstance(context: Context): WishlistDb {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    WishlistDb::class.java,
                    "wishlist.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}