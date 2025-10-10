package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.filkom.mycv2.UserData

@Composable
fun DetailScreen(userData: UserData, onDaftarBaru: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "DETAIL DATA", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Text("NIM: ${userData.nim}", textAlign = TextAlign.Center)
        Text("Nama: ${userData.nama}", textAlign = TextAlign.Center)
        Text("Email: ${userData.email}", textAlign = TextAlign.Center)
        Text("Alamat: ${userData.alamat}", textAlign = TextAlign.Center)

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onDaftarBaru, modifier = Modifier.fillMaxWidth()) {
            Text("DAFTAR BARU")
        }
    }
}

@Preview
@Composable
fun PreviewDetailScreen() {
    DetailScreen(UserData("235150700111036", "Dimas Rezananda", "dimas@gmail.com", "Malang"), {})
}
