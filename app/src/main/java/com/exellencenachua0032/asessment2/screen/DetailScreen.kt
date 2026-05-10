package com.exellencenachua0032.asessment2.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.exellencenachua0032.asessment2.R
import com.exellencenachua0032.asessment2.ui.screen.DetailViewModel
import com.exellencenachua0032.asessment2.util.ViewModelFactory
import kotlinx.coroutines.runBlocking

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavHostController, id: Long? = null) {
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val viewModel: DetailViewModel = viewModel(factory = factory)

    var namaBarang by remember { mutableStateOf("") }
    var harga by remember { mutableStateOf("") }
    var catatan by remember { mutableStateOf("") }
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Load data jika mode edit
    LaunchedEffect(id) {
        if (id != null) {
            val item = runBlocking { viewModel.getWishlistById(id) }
            item?.let {
                namaBarang = it.namaBarang
                harga = it.harga.toString()
                catatan = it.catatan
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (id == null) "Tambah Wishlist" else "Ubah Wishlist"
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        if (id == null) {
                            // Mode tambah
                            if (namaBarang.isBlank() || harga.isBlank()) {
                                Toast.makeText(
                                    context,
                                    "Nama barang dan harga tidak boleh kosong",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                val hargaLong = harga.toLongOrNull()
                                if (hargaLong == null || hargaLong <= 0) {
                                    Toast.makeText(
                                        context,
                                        "Harga harus berupa angka positif",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    viewModel.insert(namaBarang, hargaLong, catatan)
                                    navController.popBackStack()
                                }
                            }
                        } else {
                            // Mode ubah
                            if (namaBarang.isBlank() || harga.isBlank()) {
                                Toast.makeText(
                                    context,
                                    "Nama barang dan harga tidak boleh kosong",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                val hargaLong = harga.toLongOrNull()
                                if (hargaLong == null || hargaLong <= 0) {
                                    Toast.makeText(
                                        context,
                                        "Harga harus berupa angka positif",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    viewModel.update(id, namaBarang, hargaLong, catatan)
                                    navController.popBackStack()
                                }
                            }
                        }
                    }) {
                        Icon(Icons.Default.Check, contentDescription = "Simpan")
                    }

                    if (id != null) {
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Lainnya")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = namaBarang,
                onValueChange = { namaBarang = it },
                label = { Text("Nama Barang") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = harga,
                onValueChange = { harga = it },
                label = { Text("Harga (Rp)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = catatan,
                onValueChange = { catatan = it },
                label = { Text("Catatan (opsional)") },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    // Dialog konfirmasi hapus
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Hapus Wishlist") },
            text = { Text("Apakah Anda yakin ingin menghapus barang ini dari wishlist?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (id != null) {
                            viewModel.delete(id)
                        }
                        showDeleteDialog = false
                        navController.popBackStack()
                    }
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}
