package com.example.newsfeed

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

data class News(val id: Int, val title: String, val category: String)

@Composable
@Preview
fun App() {
    val creamBase = Color(0xFFEBE1D1)    // Latar Belakang
    val sageGreen = Color(0xFF41644A)    // Card/Header
    val deepGreen = Color(0xFF0D4715)    // Teks Utama
    val accentOrange = Color(0xFFE9762B)  // Tombol Aksi

    val readCountState = remember { MutableStateFlow(0) }
    val readCount by readCountState.collectAsState()
    var newsItems by remember { mutableStateOf(listOf<News>()) }

    val newsFlow = remember {
        flow {
            var id = 1
            while (true) {
                emit(News(id, "BERITA UTAMA KE-$id", if (id % 2 == 0) "ITERA" else "Umum"))
                delay(2000)
                id++
            }
        }.filter { it.category == "ITERA" }
    }

    LaunchedEffect(Unit) {
        newsFlow.collect { item -> newsItems = newsItems + item }
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = creamBase) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("News Feed Simulator", style = MaterialTheme.typography.headlineMedium, color = deepGreen)
                Text("Refi Ikhsanti (123140126)", style = MaterialTheme.typography.bodySmall, color = sageGreen)

                Card(
                    modifier = Modifier.padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = sageGreen)
                ) {
                    Text(
                        "Total Dibaca: $readCount",
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {
                    items(newsItems) { news ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(news.title, style = MaterialTheme.typography.titleMedium, color = deepGreen)
                                Text("Kategori: ${news.category}", color = sageGreen)

                                Button(
                                    onClick = { readCountState.value++ },
                                    colors = ButtonDefaults.buttonColors(containerColor = accentOrange),
                                    modifier = Modifier.align(Alignment.End)
                                ) {
                                    Text("Baca", color = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}