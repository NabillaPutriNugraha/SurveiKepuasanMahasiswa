package com.example.surveikepuasanmahasiswa.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.surveikepuasanmahasiswa.data.daftarResponden
import com.example.surveikepuasanmahasiswa.ui.components.RespondenCard

@Composable
fun DashboardScreen(onRespondenClick: (Int) -> Unit) {
    val colorList = listOf(
        listOf(Color(0xFFFFF9C4), Color.White), // Kuning-Putih
        listOf(Color(0xFFFFCDD2), Color.White), // Merah-Putih
        listOf(Color(0xFFBBDEFB), Color.White), // Biru-Putih
        listOf(Color(0xFFC8E6C9), Color.White), // Hijau-Putih
        listOf(Color(0xFFFFE0B2), Color.White),  // Oranye-Putih
        listOf(Color(0xFFC5CAE9), Color.White)  // Ungu-Putih
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Daftar Responden",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212121)
                )
            }
        }

        items(daftarResponden.size) { index ->
            val responden = daftarResponden[index]
            val colors = colorList[index % colorList.size]
            RespondenCard(
                responden = responden,
                gradientColors = colors,
                onClick = { onRespondenClick(responden.id) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}