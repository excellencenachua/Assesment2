package com.exellencenachua0032.asessment2.model
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wishlist")
data class WishlistItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val namaBarang: String,
    val harga: Long,
    val catatan: String
)