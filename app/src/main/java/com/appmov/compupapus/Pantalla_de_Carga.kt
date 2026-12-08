package com.appmov.compupapus

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun PantallaDeCargaScreen(
    onLoadingFinished: () -> Unit = {}
) {
    var progress by remember { mutableStateOf(0f) }
    var loadingText by remember { mutableStateOf("Iniciando sistema CompuPapus...") }

    // Simulate loading progress
    LaunchedEffect(Unit) {
        val steps = 100
        for (i in 1..steps) {
            delay(25)
            progress = i / 100f
            loadingText = when {
                i < 30 -> "Cargando componentes y partes..."
                i < 65 -> "Conectando con servicio técnico..."
                i < 90 -> "Preparando interfaz..."
                else -> "¡Todo listo!"
            }
        }
        delay(300)
        onLoadingFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            // Creative Logo Badge with compupapus_logo image
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                colorResource(R.color.boton_relleno),
                                colorResource(R.color.titulos).copy(alpha = 0.6f)
                            )
                        )
                    )
                    .border(2.dp, colorResource(R.color.titulos), RoundedCornerShape(28.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.compupapus_logo),
                    contentDescription = "Logo CompuPapus",
                    modifier = Modifier.size(75.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "CompuPapus",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.titulos),
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Servicio Técnico y Tienda Especializada",
                fontSize = 13.sp,
                color = colorResource(R.color.textos).copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Progress Bar
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = colorResource(R.color.titulos),
                trackColor = colorResource(R.color.relleno),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = loadingText,
                    fontSize = 12.sp,
                    color = colorResource(R.color.textos)
                )
                Text(
                    text = "${(progress * 100).toInt()}%",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.titulos)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaDeCarga() {
    PantallaDeCargaScreen()
}
