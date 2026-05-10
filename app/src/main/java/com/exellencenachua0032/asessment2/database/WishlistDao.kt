package com.exellencenachua0032.asessment2.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import com.exellencenachua0032.asessment2.model.WishlistItem

@Dao
interface WishlistDao {
    @Insert
    suspend fun insert(item: WishlistItem)

    @Update
    suspend fun update(item: WishlistItem)

    @Query("SELECT * FROM wishlist ORDER BY id DESC")
    fun getAllWishlist(): Flow<List<WishlistItem>>

    @Query("SELECT * FROM wishlist WHERE id = :id")
    suspend fun getWishlistById(id: Long): WishlistItem?

    @Query("DELETE FROM wishlist WHERE id = :id")
    suspend fun deleteById(id: Long)
}