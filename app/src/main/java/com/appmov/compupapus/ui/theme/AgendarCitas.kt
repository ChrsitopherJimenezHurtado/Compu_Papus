package com.appmov.compupapus.ui.theme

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
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.appmov.compupapus.R
import com.appmov.compupapus.ui.theme.componentes.BarraInferior
import com.appmov.compupapus.ui.theme.componentes.BarraSuperior
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState


@Composable
fun AgendarCitaScreen() {
    // estados para la lista de seleccion de servicios
    var servicioSeleccionado by remember {
        mutableStateOf("")
    }
    var expanded by remember {
        mutableStateOf(false)
    }
    val servicios = listOf(
        "Diagnóstico",
        "Mantenimiento",
        "Reparación",
        "Actualización de componentes",
        "Limpieza interna",
        "Instalación de software"
    )

    // para la fecha
    var fechaSeleccionada by remember {
        mutableStateOf("")
    }
    var mostrarCalendario by remember {
        mutableStateOf(false)
    }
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
        ) {
            // Seccion del mapa
            Spacer(modifier = Modifier.height(15.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                // MAPA! un jodido mapa
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    //Aqui ira el mapa
                }
            }
            // Boton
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
                value = "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp)
                ,colors = OutlinedTextFieldDefaults.colors(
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
            OutlinedTextField(
                value = fechaSeleccionada,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp)
                    .clickable {
                    mostrarCalendario = true
                },

                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Calendario",
                        tint = colorResource(R.color.textos)
                    )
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
            //Servicio
            Text(
                text = "Servicio a realizar",
                modifier = Modifier.padding(start = 20.dp, top = 10.dp),
                color = colorResource(R.color.textos)
            )
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 5.dp)
            ) {

                OutlinedTextField(
                    value = servicioSeleccionado,
                    onValueChange = {},
                    readOnly = true,

                    modifier = Modifier
                        .fillMaxWidth(),

                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expanded
                        )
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

                ExposedDropdownMenu(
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
                value = "",
                onValueChange = {},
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
                onClick = {},
                modifier = Modifier.align(Alignment.CenterHorizontally)
                    .width(180.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.boton_relleno)
                )
            ){
                Text("Agendar cita")
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }

    // para mostrar clendario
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
                                    java.text.SimpleDateFormat(
                                        "dd/MM/yyyy",
                                        java.util.Locale.getDefault()
                                    ).format(java.util.Date(it))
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