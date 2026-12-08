package com.appmov.compupapus.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.appmov.compupapus.R
import com.appmov.compupapus.data.Cita

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@Composable
fun AgendarCitaScreen(
    modifier: Modifier = Modifier,
    onCitaAgregada: (Cita) -> Unit = {}
) {
    var equipo by remember { mutableStateOf("") }
    var servicioSeleccionado by remember { mutableStateOf("") }
    var fechaSeleccionada by remember { mutableStateOf("") }
    var detalleFalla by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var mostrarCalendario by remember { mutableStateOf(false) }

    val servicios = listOf(
        "Diagnóstico",
        "Mantenimiento",
        "Reparación",
        "Actualización de componentes",
        "Limpieza interna",
        "Instalación de software"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo))
            .verticalScroll(rememberScrollState())
    ) {
            // Seccion del mapa con la imagen "mapa"
            Spacer(modifier = Modifier.height(15.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.mapa),
                        contentDescription = "Mapa de ubicación",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {},
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(220.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.boton_relleno)
                )
            ) {
                Text("Seleccionar tienda")
            }

            // Equipo
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Equipo a reparar",
                modifier = Modifier.padding(start = 20.dp),
                color = colorResource(R.color.textos)
            )
            OutlinedTextField(
                value = equipo,
                onValueChange = { equipo = it },
                placeholder = { Text("Ej: Laptop Lenovo / PC Gamer", color = colorResource(R.color.textos).copy(alpha = 0.5f)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = colorResource(R.color.trazo_tarjeta),
                    unfocusedBorderColor = colorResource(R.color.trazo_tarjeta),
                    focusedContainerColor = colorResource(R.color.relleno),
                    unfocusedContainerColor = colorResource(R.color.relleno),
                    focusedTextColor = colorResource(R.color.textos),
                    unfocusedTextColor = colorResource(R.color.textos),
                )
            )

            // Fecha y Hora
            Text(
                text = "Fecha y hora de visita",
                modifier = Modifier.padding(start = 20.dp, top = 10.dp),
                color = colorResource(R.color.textos)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp)
            ) {
                OutlinedTextField(
                    value = fechaSeleccionada,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text("Selecciona fecha (dd/MM/yyyy)", color = colorResource(R.color.textos).copy(alpha = 0.5f)) },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        IconButton(onClick = { mostrarCalendario = true }) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = "Calendario",
                                tint = colorResource(R.color.titulos)
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colorResource(R.color.trazo_tarjeta),
                        unfocusedBorderColor = colorResource(R.color.trazo_tarjeta),
                        focusedContainerColor = colorResource(R.color.relleno),
                        unfocusedContainerColor = colorResource(R.color.relleno),
                        focusedTextColor = colorResource(R.color.textos),
                        unfocusedTextColor = colorResource(R.color.textos),
                        cursorColor = colorResource(R.color.titulos)
                    )
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable { mostrarCalendario = true }
                ) {}
            }

            //Servicio
            Text(
                text = "Servicio a realizar",
                modifier = Modifier.padding(start = 20.dp, top = 10.dp),
                color = colorResource(R.color.textos)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp)
            ) {
                OutlinedTextField(
                    value = if (servicioSeleccionado.isBlank()) "Selecciona un servicio" else servicioSeleccionado,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colorResource(R.color.trazo_tarjeta),
                        unfocusedBorderColor = colorResource(R.color.trazo_tarjeta),
                        focusedContainerColor = colorResource(R.color.relleno),
                        unfocusedContainerColor = colorResource(R.color.relleno),
                        focusedTextColor = if (servicioSeleccionado.isBlank()) colorResource(R.color.textos).copy(alpha = 0.5f) else colorResource(R.color.textos),
                        unfocusedTextColor = if (servicioSeleccionado.isBlank()) colorResource(R.color.textos).copy(alpha = 0.5f) else colorResource(R.color.textos),
                    )
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable { expanded = !expanded }
                ) {}

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    }
                ) {
                    servicios.forEach { servicio ->
                        DropdownMenuItem(
                            text = {
                                Text(servicio)
                            },
                            onClick = {
                                servicioSeleccionado = servicio
                                expanded = false
                            }
                        )
                    }
                }
            }

            // detalle
            Text(
                text = "Detalle de falla",
                modifier = Modifier.padding(start = 20.dp, top= 10.dp),
                color = colorResource(R.color.textos)
            )
            OutlinedTextField(
                value = detalleFalla,
                onValueChange = { detalleFalla = it },
                placeholder = { Text("Describe el problema...", color = colorResource(R.color.textos).copy(alpha = 0.5f)) },
                modifier = Modifier.fillMaxWidth()
                    .height(120.dp)
                    .padding(horizontal =20.dp, vertical = 5.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = colorResource(R.color.trazo_tarjeta),
                    unfocusedBorderColor = colorResource(R.color.trazo_tarjeta),
                    focusedContainerColor = colorResource(R.color.relleno),
                    unfocusedContainerColor = colorResource(R.color.relleno),
                    focusedTextColor = colorResource(R.color.textos),
                    unfocusedTextColor = colorResource(R.color.textos),
                    cursorColor = colorResource(R.color.titulos)
                )
            )

            // boton de agendar la cita
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    val equipoFinal = if (equipo.isNotBlank()) equipo else "Equipo General"
                    val fechaFinal = if (fechaSeleccionada.isNotBlank()) fechaSeleccionada else "25/11/2026"
                    val servicioFinal = if (servicioSeleccionado.isNotBlank()) servicioSeleccionado else "Mantenimiento"
                    val detalleFinal = if (detalleFalla.isNotBlank()) detalleFalla else "Revisión técnica general"

                    val nuevaCita = Cita(
                        equipo = equipoFinal,
                        fechaHora = fechaFinal,
                        tipoServicio = servicioFinal,
                        detalle = detalleFinal,
                        estado = "En espera"
                    )
                    onCitaAgregada(nuevaCita)
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
                    .width(220.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.boton_relleno)
                )
            ){
                Text("Agendar cita")
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

    // para mostrar calendario
    if (mostrarCalendario) {

        val datePickerState = rememberDatePickerState()

        DatePickerDialog(
            onDismissRequest = {
                mostrarCalendario = false
            },
            confirmButton = {
                TextButton(
                    onClick = {

                        fechaSeleccionada =
                            datePickerState.selectedDateMillis
                                ?.let {
                                    SimpleDateFormat(
                                        "dd/MM/yyyy",
                                        Locale.getDefault()
                                    ).format(Date(it))
                                } ?: ""

                        mostrarCalendario = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        mostrarCalendario = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(
                state = datePickerState
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAgendarCita(){
    AgendarCitaScreen()
}
