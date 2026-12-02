package com.appmov.compupapus

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.ui.theme.CompuPapusTheme
import com.appmov.compupapus.ui.theme.componentes.BarraInferior
import com.appmov.compupapus.ui.theme.componentes.BarraSuperior

@Composable
fun SeguirEnvioScreen() {
    var busquedaMapa by remember { mutableStateOf("") }
    var equipo by remember { mutableStateOf("") }
    var fechaHora by remember { mutableStateOf("") }
    var servicio by remember { mutableStateOf("") }
    var detalle by remember { mutableStateOf("") }
    
    var showErrors by remember { mutableStateOf(false) }

    val isFormValid = equipo.isNotBlank() && fechaHora.isNotBlank() && servicio.isNotBlank() && detalle.isNotBlank()

    Scaffold(
        topBar = {
            BarraSuperior()
        },
        bottomBar = {
            BarraInferior()
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(colorResource(R.color.fondo))
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Title
            Text(
                text = "Agendar Cita",
                fontSize = 28.sp,
                color = colorResource(R.color.titulos),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Map Section (Simulating real map with search bar and pin)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(colorResource(R.color.relleno))
                    .border(1.dp, colorResource(R.color.trazo_tarjeta), RoundedCornerShape(12.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF1E293B))
                ) {
                    // Search bar inside map
                    OutlinedTextField(
                        value = busquedaMapa,
                        onValueChange = { busquedaMapa = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                            .align(Alignment.TopCenter),
                        shape = RoundedCornerShape(24.dp),
                        placeholder = { Text("Busca la dirección...", color = Color.Gray) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Buscar dirección",
                                tint = colorResource(R.color.titulos)
                            )
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = colorResource(R.color.fondo),
                            unfocusedContainerColor = colorResource(R.color.fondo),
                            focusedBorderColor = colorResource(R.color.titulos),
                            unfocusedBorderColor = colorResource(R.color.trazo_tarjeta),
                            focusedTextColor = colorResource(R.color.textos),
                            unfocusedTextColor = colorResource(R.color.textos)
                        )
                    )

                    // Center Map Pin
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Ubicación en mapa",
                        tint = Color.Red,
                        modifier = Modifier
                            .size(48.dp)
                            .align(Alignment.Center)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Seleccionar tienda Button
            Button(
                onClick = { /* Acción seleccionar tienda */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.boton_relleno)
                )
            ) {
                Text(
                    text = "Seleccionar tienda",
                    color = colorResource(R.color.textos),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Form Fields
            // 1. Equipo a reparar
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Equipo a reparar",
                    color = colorResource(R.color.textos),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = equipo,
                    onValueChange = { equipo = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = colorResource(R.color.relleno),
                        unfocusedContainerColor = colorResource(R.color.relleno),
                        focusedBorderColor = if (showErrors && equipo.isBlank()) Color.Red else colorResource(R.color.titulos),
                        unfocusedBorderColor = if (showErrors && equipo.isBlank()) Color.Red else colorResource(R.color.trazo_tarjeta),
                        focusedTextColor = colorResource(R.color.textos),
                        unfocusedTextColor = colorResource(R.color.textos)
                    )
                )
                if (showErrors && equipo.isBlank()) {
                    Text(
                        text = "*Campo obligatorio",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 2. Fecha y hora de visita
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Fecha y hora de visita",
                    color = colorResource(R.color.textos),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = fechaHora,
                    onValueChange = { fechaHora = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = "Calendario",
                            tint = colorResource(R.color.iconos)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = colorResource(R.color.relleno),
                        unfocusedContainerColor = colorResource(R.color.relleno),
                        focusedBorderColor = if (showErrors && fechaHora.isBlank()) Color.Red else colorResource(R.color.titulos),
                        unfocusedBorderColor = if (showErrors && fechaHora.isBlank()) Color.Red else colorResource(R.color.trazo_tarjeta),
                        focusedTextColor = colorResource(R.color.textos),
                        unfocusedTextColor = colorResource(R.color.textos)
                    )
                )
                if (showErrors && fechaHora.isBlank()) {
                    Text(
                        text = "*Campo obligatorio",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 3. Servicio a realizar
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Servicio a realizar",
                    color = colorResource(R.color.textos),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = servicio,
                    onValueChange = { servicio = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Desplegar servicio",
                            tint = colorResource(R.color.iconos)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = colorResource(R.color.relleno),
                        unfocusedContainerColor = colorResource(R.color.relleno),
                        focusedBorderColor = if (showErrors && servicio.isBlank()) Color.Red else colorResource(R.color.titulos),
                        unfocusedBorderColor = if (showErrors && servicio.isBlank()) Color.Red else colorResource(R.color.trazo_tarjeta),
                        focusedTextColor = colorResource(R.color.textos),
                        unfocusedTextColor = colorResource(R.color.textos)
                    )
                )
                if (showErrors && servicio.isBlank()) {
                    Text(
                        text = "*Campo obligatorio",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. Detalle de falla
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "*Detalle de falla",
                    color = colorResource(R.color.textos),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = detalle,
                    onValueChange = { detalle = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = colorResource(R.color.relleno),
                        unfocusedContainerColor = colorResource(R.color.relleno),
                        focusedBorderColor = if (showErrors && detalle.isBlank()) Color.Red else colorResource(R.color.titulos),
                        unfocusedBorderColor = if (showErrors && detalle.isBlank()) Color.Red else colorResource(R.color.trazo_tarjeta),
                        focusedTextColor = colorResource(R.color.textos),
                        unfocusedTextColor = colorResource(R.color.textos)
                    )
                )
                if (showErrors && detalle.isBlank()) {
                    Text(
                        text = "*Campo obligatorio",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Button ("Listo" when valid or "Agendar cita")
            Button(
                onClick = {
                    if (isFormValid) {
                        showErrors = false
                        // Acción exitosa
                    } else {
                        showErrors = true
                    }
                },
                modifier = Modifier
                    .width(160.dp)
                    .height(45.dp),
                shape = RoundedCornerShape(22.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFormValid) Color.Green else colorResource(R.color.boton_relleno),
                    disabledContainerColor = colorResource(R.color.trazo_tarjeta)
                )
            ) {
                Text(
                    text = if (isFormValid) "Listo" else "Agendar cita",
                    color = if (isFormValid) Color.Black else colorResource(R.color.textos),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (showErrors && !isFormValid) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "En caso de presionar \"agendar cita\" sin haber completado los campos, el botón se marca con error y muestra campos obligatorios.",
                    color = Color.Red,
                    fontSize = 11.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// Preview de pantalla
@Preview(showBackground = true)
@Composable
fun PreviewSeguirEnvio() {
    CompuPapusTheme {
        SeguirEnvioScreen()
    }
}
