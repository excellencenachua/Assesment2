package com.exellencenachua0032.asessment2.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.exellencenachua0032.asessment2.database.WishlistDao
import com.exellencenachua0032.asessment2.model.WishlistItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailViewModel(private val dao: WishlistDao) : ViewModel() {

    suspend fun getWishlistById(id: Long): WishlistItem? {
        return dao.getWishlistById(id)
    }

    fun insert(namaBarang: String, harga: Long, catatan: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val item = WishlistItem(
                namaBarang = namaBarang,
                harga = harga,
                catatan = catatan
            )
            dao.insert(item)
        }
    }

    fun update(id: Long, namaBarang: String, harga: Long, catatan: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val item = WishlistItem(
                id = id,
                namaBarang = namaBarang,
                harga = harga,
                catatan = catatan
            )
            dao.update(item)
        }
    }

    fun delete(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteById(id)
        }
    }
}