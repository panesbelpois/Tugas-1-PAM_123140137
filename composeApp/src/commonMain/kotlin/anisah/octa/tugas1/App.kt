package anisah.octa.tugas1

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- DEFINISI WARNA ---
val SoftPink = Color(0xFFFFC1CC) // Pink lembut untuk background
val DarkPink = Color(0xFFD81B60) // Pink tua untuk tombol
val TextColor = Color(0xFF4A4A4A) // Abu tua agar teks mudah dibaca

@Composable
fun App() {
    MaterialTheme {
        // Surface: Mengatur warna latar belakang satu layar penuh
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = SoftPink
        ) {
            // LOGIKA DETEKSI PLATFORM
            // Mengambil nama dari file Platform.kt (Android/Desktop)
            // 'remember' dipakai agar tidak dipanggil ulang terus menerus
            val platformName = remember { getPlatform().name }

            var showContent by remember { mutableStateOf(false) }

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // 1. Teks Nama
                Text(
                    text = "Halo, Anisah Octa Rohila!",
                    style = TextStyle(
                        fontFamily = FontFamily.SansSerif, // Mirip Poppins
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = TextColor
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                // 2. Teks NIM
                Text(
                    text = "NIM: 123140137",
                    style = TextStyle(
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 18.sp,
                        color = TextColor
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // 3. Tombol
                Button(
                    onClick = { showContent = !showContent },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DarkPink,
                        contentColor = Color.White
                    )
                ) {
                    Text("Cek Platform")
                }

                // 4. Hasil Deteksi Platform (Muncul saat tombol diklik)
                AnimatedVisibility(showContent) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Running on:",
                            fontSize = 14.sp,
                            color = TextColor
                        )
                        Text(
                            text = platformName, // <--- Ini bagian pintarnya!
                            style = TextStyle(
                                fontFamily = FontFamily.Monospace, // Font ala koding
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = DarkPink
                            )
                        )
                    }
                }
            }
        }
    }
}