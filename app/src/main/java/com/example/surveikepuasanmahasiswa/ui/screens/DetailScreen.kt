package com.example.surveikepuasanmahasiswa.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.surveikepuasanmahasiswa.data.Responden
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.graphics.Brush

private val fotoLabels = listOf(
    listOf("Parkiran Mobil", "Parkiran Motor\nMahasiswa", "Parkiran Motor\nDosen", "Dokumentasi"),
    listOf("Parkiran FH", "Dokumentasi"),
    listOf("Ruangan", "Dokumentasi"),
    listOf("Dokumentasi", "Parkiran 1", "Parkiran 2", "Parkiran 3", "Parkiran 4"),
    listOf("Dokumentasi", "Kantin", "Parkiran Mobil", "Parkiran Motor"),
    listOf("Dokumentasi", "lorong", "Didalam Kampus", "Ruang Kelas", "Lecture")
)

private val ratingLabels = listOf("Sangat\nTidak Puas", "Tidak\nPuas", "Biasa\nSaja", "Puas", "Sangat\nPuas")

@Composable
fun DetailScreen(responden: Responden, onBack: () -> Unit, onPlayClick: () -> Unit) {
    var rating by remember { mutableIntStateOf(responden.rating) }
    val scrollState = rememberScrollState()

    val labels = fotoLabels.getOrElse(responden.id - 1) { emptyList() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFBCDC), Color(0xFFD2FFFF))
                )
            )
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFFEEEEEE),
            modifier = Modifier
                .clickable {
                    onPlayClick()
                    onBack() }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    modifier = Modifier.size(16.dp),
                    tint = Color(0xFF424242)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Back",
                    fontSize = 14.sp,
                    color = Color(0xFF424242)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Detail Survei: ${responden.namaFakultas}",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF212121)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Foto Fasilitas Kampus",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF212121)
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(responden.fotoFasilitas) { index, fotoId ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = fotoId),
                        contentDescription = "Fasilitas",
                        modifier = Modifier
                            .size(width = 110.dp, height = 90.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = labels.getOrElse(index) { "Foto ${index + 1}" },
                        fontSize = 11.sp,
                        color = Color(0xFF616161),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        modifier = Modifier.width(110.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Deskripsi Singkat",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF212121)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Text(
                text = responden.deskripsi,
                modifier = Modifier.padding(14.dp),
                fontSize = 14.sp,
                color = Color(0xFF424242),
                lineHeight = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Bagaimana kualitas fasilitas kampus?",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF212121)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            for (i in 1..5) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = ratingLabels[i - 1],
                        tint = if (i <= rating) Color(0xFFB5737A) else Color(0xFFB5737A).copy(alpha = 0.25f),
                        modifier = Modifier
                            .size(36.dp)
                            .clickable {
                                onPlayClick()
                                rating = i }
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = ratingLabels[i - 1],
                        fontSize = 10.sp,
                        color = Color(0xFF757575),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        val interactionSource = remember { MutableInteractionSource() }
        val isPressed by interactionSource.collectIsPressedAsState()

        val buttonColor = if (isPressed) Color(0xFF8B4F55) else Color(0xFFB5737A) // gelap saat ditekan

        Button(
            onClick = { onPlayClick() },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonColor
            ),
            interactionSource = interactionSource
        ) {
            Text(
                text = "Kirim Survei",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}