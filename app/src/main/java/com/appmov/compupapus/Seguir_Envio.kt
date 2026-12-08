package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.ui.theme.CompuPapusTheme

data class PedidoRastreo(
    val numeroLote: String,
    val estadoIndex: Int,
    val fechaEntrega: String,
    val descripcionEstado: String
)

@Composable
fun SeguirEnvioScreen(modifier: Modifier = Modifier) {
    var numeroGuia by remember { mutableStateOf("") }
    var pedidoEncontrado by remember { mutableStateOf<PedidoRastreo?>(null) }
    var mensajeError by remember { mutableStateOf("") }

    val ejemplosPedidos = listOf(
        PedidoRastreo("20261104001", 1, "15/12/2026", "Hemos recibido tu pedido."),
        PedidoRastreo("20261104002", 2, "13/12/2026", "Estamos preparando tu pedido."),
        PedidoRastreo("20261104003", 3, "11/12/2026", "Tu pedido está siendo enviado."),
        PedidoRastreo("20261104004", 4, "09/12/2026", "¡Disfruta tu pedido!")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Title & Subtitle
        Text(
            text = "¡Sigue tu pedido!",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = White,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Consulta dónde está el pedido y cuándo llegará.",
            fontSize = 13.sp,
            color = Muted,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Input Número de lote / guía Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Panel),
            border = BorderStroke(1.dp, Border)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Número de lote / Guía",
                    fontSize = 14.sp,
                    color = Muted,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.align(Alignment.Start)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = numeroGuia,
                    onValueChange = { numeroGuia = it; mensajeError = "" },
                    placeholder = { Text("Ej: 20261104001", color = Muted, fontSize = 13.sp) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Cyan,
                        unfocusedBorderColor = Border,
                        focusedContainerColor = Panel2,
                        unfocusedContainerColor = Panel2,
                        focusedTextColor = White,
                        unfocusedTextColor = White,
                        cursorColor = Cyan
                    )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Ejemplos: 20261104001 | 002 | 003 | 004",
                    fontSize = 10.sp,
                    color = Cyan.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
            }
        }

        if (mensajeError.isNotBlank()) {
            Text(text = mensajeError, color = Color(0xFFFF5252), fontSize = 12.sp)
        }

        // Rastrear Pedido Button
        PrimaryButton("RASTREAR PEDIDO") {
            val encontrado = ejemplosPedidos.find { it.numeroLote.trim() == numeroGuia.trim() }
            if (encontrado != null) {
                pedidoEncontrado = encontrado
                mensajeError = ""
            } else if (numeroGuia.isBlank()) {
                mensajeError = "Por favor ingresa un número de lote."
                pedidoEncontrado = null
            } else {
                mensajeError = "Número de lote no encontrado. Prueba con 20261104001, 002, 003 o 004."
                pedidoEncontrado = null
            }
        }

        // Estado de tu pedido header Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Panel),
            border = BorderStroke(1.dp, Border)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Estado de tu pedido",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
            }
        }

        val activeIndex = pedidoEncontrado?.estadoIndex ?: 0

        // Step 1: Pedido recibido
        TrackingStepCard(
            title = "1 Pedido recibido",
            subtitle = "Hemos recibido tu pedido.",
            isActive = activeIndex == 1
        )

        // Step 2: En preparación
        TrackingStepCard(
            title = "2 En preparación",
            subtitle = "Estamos preparando tu pedido.",
            isActive = activeIndex == 2
        )

        // Step 3: En camino
        TrackingStepCard(
            title = "3 En camino",
            subtitle = "Tu pedido está siendo enviado.",
            isActive = activeIndex == 3
        )

        // Step 4: Pedido entregado
        TrackingStepCard(
            title = "4 Pedido entregado",
            subtitle = "¡Disfruta tu pedido!",
            isActive = activeIndex == 4
        )

        // Footer Info Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Panel),
            border = BorderStroke(1.dp, Border)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Fecha de entrega: ${pedidoEncontrado?.fechaEntrega ?: "---"}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "¿Necesitas ayuda? Contáctanos.",
                    fontSize = 13.sp,
                    color = Cyan
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun TrackingStepCard(
    title: String,
    subtitle: String,
    isActive: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isActive) Blue else Panel
        ),
        border = BorderStroke(
            1.dp,
            if (isActive) Cyan else Border
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (isActive) Cyan else White
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = if (isActive) White.copy(alpha = 0.9f) else Muted
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSeguirEnvio() {
    CompuPapusTheme {
        SeguirEnvioScreen()
    }
}
