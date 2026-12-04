package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Monitor
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.TabletAndroid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.ui.theme.CompuPapusTheme
import com.appmov.compupapus.ui.theme.componentes.BarraInferior
import com.appmov.compupapus.ui.theme.componentes.BarraSuperior
import com.jared.app.AppTextField
import com.jared.app.Border
import com.jared.app.Cyan
import com.jared.app.Muted
import com.jared.app.Panel
import com.jared.app.Panel2
import com.jared.app.PrimaryButton
import com.jared.app.SectionCard
import com.jared.app.SummaryLineRow
import com.jared.app.White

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

@Composable
fun AddCardScreen(onSave: (String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var number by remember { mutableStateOf("") }
    var expiry by remember { mutableStateOf("") }
    var cvc by remember { mutableStateOf("") }
    var saveCard by remember { mutableStateOf(true) }
    val digits = number.filter(Char::isDigit).take(16)
    val formatted = digits.chunked(4).joinToString(" ")
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
        Text("Agrega una tarjeta", color = Cyan, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 7.dp))
        Text("La información se usa solo para esta demostración.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp, bottom = 14.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Panel2), shape = RoundedCornerShape(18.dp), border = BorderStroke(
            1.dp,
            Border
        )
        ) {
            Column(Modifier.fillMaxWidth().padding(17.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("JARED", color = Cyan, fontWeight = FontWeight.Bold, letterSpacing = 2.sp); Icon(Icons.Default.CreditCard, null, tint = Cyan) }
                Spacer(Modifier.height(25.dp))
                Text(if (formatted.isBlank()) "••••  ••••  ••••  ••••" else formatted, color = White, fontSize = 19.sp, letterSpacing = 1.sp)
                Spacer(Modifier.height(17.dp))
                Text(if (name.isBlank()) "NOMBRE DEL TITULAR" else name.uppercase(), color = Muted, fontSize = 10.sp)
                Spacer(Modifier.height(5.dp))
                Text(if (expiry.isBlank()) "MM/AA" else expiry, color = White, fontSize = 11.sp)
            }
        }
        Spacer(Modifier.height(17.dp))
        AppTextField(
            "Nombre del titular",
            "Como aparece en la tarjeta",
            value = name,
            onValueChange = { name = it })
        AppTextField(
            "Número de tarjeta",
            "1234 5678 9012 3456",
            value = formatted,
            onValueChange = { number = it.filter(Char::isDigit).take(16) },
            keyboard = KeyboardType.Number
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.weight(1f)) {
                AppTextField(
                    "Vencimiento",
                    "MM/AA",
                    value = expiry,
                    onValueChange = { expiry = it.take(5) },
                    keyboard = KeyboardType.Number
                )
            }
            Box(Modifier.weight(1f)) {
                AppTextField(
                    "CVV",
                    "123",
                    value = cvc,
                    onValueChange = { cvc = it.filter(Char::isDigit).take(4) },
                    keyboard = KeyboardType.Number,
                    secure = true
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { saveCard = !saveCard }) {
            Checkbox(checked = saveCard, onCheckedChange = { saveCard = it }, colors = CheckboxDefaults.colors(checkedColor = Cyan, uncheckedColor = Muted))
            Text("Guardar tarjeta para próximas compras", color = White, fontSize = 12.sp)
        }
        Spacer(Modifier.height(6.dp))
        PrimaryButton("Guardar tarjeta", {
            if (name.isNotBlank() && digits.length >= 12 && expiry.isNotBlank() && cvc.length >= 3) {
                onSave(name, digits.takeLast(4))
            }
        })
        Text("No ingreses información real: esta pantalla es una maqueta visual, sin pasarela de pago.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 10.dp, bottom = 18.dp))
    }
}

@Composable
fun RegisterScreen(message: String, onRegister: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
        Text("Registro", color = Cyan, fontSize = 27.sp, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp, bottom = 5.dp))
        Text("Crea tu cuenta para continuar", color = Muted, fontSize = 13.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 16.dp))
        AppTextField("Nombre(s)", "Escribe tu nombre")
        AppTextField("Apellido paterno", "Tu apellido paterno")
        AppTextField("Apellido materno", "Tu apellido materno")
        AppTextField("Correo", "nombre@correo.com", keyboard = KeyboardType.Email)
        AppTextField("Teléfono", "10 dígitos", keyboard = KeyboardType.Phone)
        Spacer(Modifier.height(8.dp))
        PrimaryButton("Registrarme", onRegister)
        if (message.isNotBlank()) Text(message, color = Cyan, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(17.dp))
        Row(verticalAlignment = Alignment.CenterVertically) { HorizontalDivider(Modifier.weight(1f), color = Border); Text("  O entra con  ", color = Muted, fontSize = 12.sp); HorizontalDivider(Modifier.weight(1f), color = Border) }
        Spacer(Modifier.height(13.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            SocialButton("f", Color(0xFF1877F2)); Spacer(Modifier.width(18.dp)); SocialButton("G", Color(0xFFF4B400)); Spacer(Modifier.width(18.dp)); SocialButton("𝕏", White)
        }
        Spacer(Modifier.height(22.dp))
    }
}

@Composable
fun SocialButton(label: String, tint: Color) {
    Surface(shape = CircleShape, color = Panel2, border = BorderStroke(1.dp, Border), modifier = Modifier.size(45.dp).clickable { }) {
        Box(contentAlignment = Alignment.Center) { Text(label, color = tint, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
    }
}

@Composable
fun CheckoutScreen(
    selectedMethod: String,
    onMethod: (String) -> Unit,
    selectedPickup: String,
    onPickup: (String) -> Unit,
    onAddCard: () -> Unit,
    onContinue: () -> Unit
) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
        Text("Revisa tu pedido", color = Cyan, fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 5.dp, bottom = 12.dp))
        SectionCard("Detalle de compra") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Devices,
                    contentDescription = null,
                    tint = Cyan,
                    modifier = Modifier.size(37.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        "Servicio técnico",
                        color = White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    ); Text("Diagnóstico + reparación", color = Muted, fontSize = 11.sp)
                }
                Text("$3,499.00", color = White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
            }
            Spacer(Modifier.height(8.dp)); HorizontalDivider(color = Border); Spacer(
            Modifier.height(
                8.dp
            )
        )
            Text("Protector y accesorios", color = Muted, fontSize = 11.sp)
        }
        Spacer(Modifier.height(12.dp))
        SectionCard("Entrega o recolección") {
            SelectableRow(
                "Envío a domicilio",
                "Recíbelo en tu dirección · $249.00",
                selectedPickup == "Envío a domicilio"
            ) { onPickup("Envío a domicilio") }
            SelectableRow(
                "Recoger en sucursal",
                "Sin costo · listo en 2–3 días",
                selectedPickup == "Recoger en sucursal"
            ) { onPickup("Recoger en sucursal") }
        }
        Spacer(Modifier.height(12.dp))
        SectionCard("Forma de pago") {
            SelectableRow(
                "Tarjeta de crédito",
                "Visa, Mastercard o Amex",
                selectedMethod == "Tarjeta de crédito"
            ) { onMethod("Tarjeta de crédito") }
            SelectableRow(
                "Tarjeta de débito",
                "Pago seguro con tarjeta",
                selectedMethod == "Tarjeta de débito"
            ) { onMethod("Tarjeta de débito") }
            SelectableRow(
                "Pago en efectivo",
                "Genera una referencia de pago",
                selectedMethod == "Pago en efectivo"
            ) { onMethod("Pago en efectivo") }
            Text(
                "＋ Añadir tarjeta",
                color = Cyan,
                fontSize = 12.sp,
                modifier = Modifier.clickable(onClick = onAddCard).padding(top = 10.dp)
            )
        }
        Spacer(Modifier.height(12.dp))
        SummaryCard()
        Spacer(Modifier.height(14.dp))
        PrimaryButton("Continuar al pago", onContinue)
        Text("Tus datos están protegidos durante el proceso.", color = Muted, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 9.dp, bottom = 14.dp))
    }
}

@Composable
fun SelectableRow(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onClick, colors = RadioButtonDefaults.colors(selectedColor = Cyan, unselectedColor = Muted), modifier = Modifier.size(34.dp))
        Spacer(Modifier.width(7.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
        if (selected) Icon(Icons.Default.Check, contentDescription = "Seleccionado", tint = Cyan, modifier = Modifier.size(17.dp))
    }
}

@Composable
fun SummaryCard() {
    SectionCard("Resumen de compra") {
        SummaryLineRow("Productos y servicio", "$3,499.00", false)
        SummaryLineRow("Envío", "$249.00", false)
        HorizontalDivider(color = Border, modifier = Modifier.padding(vertical = 8.dp))
        SummaryLineRow("Total", "$3,748.00", highlight = true)
    }
}

@Composable
fun HomeScreen(onBook: () -> Unit, onShop: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
        Spacer(Modifier.height(8.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.fillMaxWidth().padding(17.dp)) {
                Text("¿Tu equipo necesita ayuda?", color = White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(5.dp))
                Text("Servicio técnico confiable para tus dispositivos.", color = Muted, fontSize = 13.sp)
                Spacer(Modifier.height(14.dp))
                PrimaryButton("AGENDA TU CITA", onBook)
            }
        }
        Spacer(Modifier.height(22.dp))
        SectionHeading("Reparación de equipos", "Encuentra el servicio para tu dispositivo")
        Spacer(Modifier.height(10.dp))
        val devices = listOf(
            Triple("Laptop", "Diagnóstico y reparación", Icons.Default.Devices),
            Triple("Computadora", "Mantenimiento completo", Icons.Default.Monitor),
            Triple("Tablet", "Pantalla, batería y más", Icons.Default.TabletAndroid),
            Triple("Celular", "Reparación especializada", Icons.Default.Smartphone)
        )
        devices.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { (name, desc, icon) -> DeviceCard(name, desc, icon, onShop, Modifier.weight(1f)) }
            }
            Spacer(Modifier.height(10.dp))
        }
        Spacer(Modifier.height(8.dp))
        SectionHeading("Accesorios y soluciones", "Todo lo que tu equipo necesita")
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            ServiceTile("Accesorios", "Cargadores y más", Icons.Default.PhoneAndroid, onShop, Modifier.weight(1f))
            ServiceTile("Protección", "Cuida tus equipos", Icons.Default.Security, onShop, Modifier.weight(1f))
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun SectionHeading(title: String, subtitle: String) {
    Column {
        Text(title, color = Cyan, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        Text(subtitle, color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun DeviceCard(name: String, desc: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp), border = BorderStroke(1.dp, Border)) {
        Column(Modifier.fillMaxWidth().padding(12.dp)) {
            Icon(icon, contentDescription = null, tint = Cyan, modifier = Modifier.size(29.dp))
            Spacer(Modifier.height(8.dp))
            Text(name, color = White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(desc, color = Muted, fontSize = 10.sp, minLines = 2)
            Spacer(Modifier.height(8.dp))
            Text("Ver servicio  ›", color = Cyan, fontSize = 11.sp, modifier = Modifier.clickable(onClick = onClick))
        }
    }
}

@Composable
fun ServiceTile(title: String, subtitle: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier.clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, Border)) {
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Cyan, modifier = Modifier.size(27.dp))
            Spacer(Modifier.width(9.dp))
            Column {
                Text(title, color = White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = Muted, fontSize = 9.sp)
            }
        }
    }
}

@Composable
fun PaymentScreen(method: String, card: String, onMethod: (String) -> Unit, onAddCard: () -> Unit, onFinish: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
        Text("Elige cómo quieres pagar", color = Cyan, fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.padding(top = 7.dp, bottom = 5.dp))
        Text("Selecciona un método para completar tu compra.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(bottom = 14.dp))
        SectionCard("Métodos disponibles") {
            SelectableRow(
                "Tarjeta de crédito",
                card,
                method == "Tarjeta de crédito"
            ) { onMethod("Tarjeta de crédito") }
            SelectableRow(
                "Tarjeta de débito",
                "Visa o Mastercard",
                method == "Tarjeta de débito"
            ) { onMethod("Tarjeta de débito") }
            SelectableRow(
                "PayPal",
                "Paga con tu cuenta PayPal",
                method == "PayPal"
            ) { onMethod("PayPal") }
            SelectableRow(
                "Efectivo en tienda",
                "OXXO · referencia válida por 3 días",
                method == "Efectivo en tienda"
            ) { onMethod("Efectivo en tienda") }
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = onAddCard, modifier = Modifier.fillMaxWidth().height(50.dp), border = BorderStroke(1.dp, Cyan), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Cyan)) {
            Icon(Icons.Default.CreditCard, contentDescription = null); Spacer(Modifier.width(8.dp)); Text("Añadir una tarjeta nueva")
        }
        Spacer(Modifier.height(12.dp))
        SectionCard("Resumen de compra") {
            SummaryLineRow("Productos y servicio", "$3,499.00", false)
            SummaryLineRow("Envío", "$249.00", false)
            HorizontalDivider(color = Border, modifier = Modifier.padding(vertical = 8.dp))
            SummaryLineRow("Total a pagar", "$3,748.00", highlight = true)
        }
        Spacer(Modifier.height(13.dp))
        PrimaryButton("Pagar $3,748.00", onFinish)
        Row(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 16.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Security, contentDescription = null, tint = Cyan, modifier = Modifier.size(14.dp)); Spacer(Modifier.width(5.dp)); Text("Pago protegido y encriptado", color = Muted, fontSize = 10.sp)
        }
    }
}