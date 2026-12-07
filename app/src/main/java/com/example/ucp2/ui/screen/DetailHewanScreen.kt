package com.example.ucp2.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ucp2.viewmodel.HewanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailHewanScreen(
    hewanId: Int,
    hewanViewModel: HewanViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: (Int) -> Unit
) {
    val uiState = hewanViewModel.uiState
    val hewan = uiState.selectedHewan

    LaunchedEffect(hewanId) {
        hewanViewModel.loadHewanById(hewanId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Data Hewan") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    if (hewan != null) {
                        IconButton(onClick = { onNavigateToEdit(hewan.id) }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit Hewan")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                uiState.errorMessage != null -> {
                    Text(
                        text = uiState.errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                hewan != null -> {
                    val isTersedia = hewan.status.equals("tersedia", ignoreCase = true)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = hewan.nama,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Surface(
                                    color = if (isTersedia) Color(0xFFDFF5E3) else Color(0xFFFFE2E0),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = hewan.status.uppercase(),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isTersedia) Color(0xFF1E7E34) else Color(0xFFC62828)
                                    )
                                }
                            }

                            HorizontalDivider()

                            DetailRow(label = "ID Hewan", value = "#${hewan.id}")
                            DetailRow(label = "Jenis Hewan", value = hewan.jenis)
                            DetailRow(
                                label = "Tanggal Lahir",
                                value = hewan.tanggalLahir ?: "Tidak dicantumkan"
                            )
                            DetailRow(label = "Harga Jual", value = formatRupiah(hewan.harga))

                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = { onNavigateToEdit(hewan.id) },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Ubah Data Hewan")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}