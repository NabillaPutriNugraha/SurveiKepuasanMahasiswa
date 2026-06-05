package com.example.surveikepuasanmahasiswa

import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.surveikepuasanmahasiswa.data.daftarResponden
import com.example.surveikepuasanmahasiswa.ui.screens.DashboardScreen
import com.example.surveikepuasanmahasiswa.ui.screens.DetailScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val mediaPlayer = remember {
        MediaPlayer.create(context, R.raw.bg_music).apply {
            isLooping = true
        }
    }

    val soundPool = remember {
        SoundPool.Builder()
            .setMaxStreams(3)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .build()
    }
    var clickSoundId by remember { mutableIntStateOf(0) }
    var isSoundReady by remember { mutableStateOf(false) }

    LaunchedEffect(soundPool) {
        soundPool.setOnLoadCompleteListener { _, sampleId, status ->
            if (status == 0) {
                clickSoundId = sampleId
                isSoundReady = true
            }
        }
        soundPool.load(context, R.raw.click_sound, 1)
    }

    val playClick: () -> Unit = {
        if (isSoundReady) soundPool.play(clickSoundId, 1f, 1f, 0, 0, 1f)
    }

    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer.stop()
            mediaPlayer.release()
            soundPool.release()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFDE8E8)
    ) {
        NavHost(navController = navController, startDestination = "dashboard") {
            composable("dashboard") {

                LaunchedEffect(Unit) {
                    if (mediaPlayer.isPlaying) {
                        mediaPlayer.pause()
                        mediaPlayer.seekTo(0)
                    }
                }
                DashboardScreen(
                    onRespondenClick = { id ->
                        playClick()
                        navController.navigate("detail/$id")
                    }
                )
            }
            composable("detail/{respondenId}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("respondenId")?.toInt() ?: 1
                val responden = daftarResponden.find { it.id == id }!!

                LaunchedEffect(Unit) {
                    if (!mediaPlayer.isPlaying) mediaPlayer.start()
                }

                DetailScreen(
                    responden = responden,
                    onBack = {
                        playClick()
                        navController.popBackStack()
                    },
                    onPlayClick = playClick
                )
            }
        }
    }
}