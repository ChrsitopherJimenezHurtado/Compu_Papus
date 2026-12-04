package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
        Card(colors = CardDefaults.cardColors(containerColor = Panel2), shape = RoundedCornerShape(18.dp), border = BorderStroke(1.dp, Border)) {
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
        AppTextField("Nombre del titular", "Como aparece en la tarjeta", value = name, onValueChange = { name = it })
        AppTextField("Número de tarjeta", "1234 5678 9012 3456", value = formatted, onValueChange = { number = it.filter(Char::isDigit).take(16) }, keyboard = KeyboardType.Number)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.weight(1f)) { AppTextField("Vencimiento", "MM/AA", value = expiry, onValueChange = { expiry = it.take(5) }, keyboard = KeyboardType.Number) }
            Box(Modifier.weight(1f)) { AppTextField("CVV", "123", value = cvc, onValueChange = { cvc = it.filter(Char::isDigit).take(4) }, keyboard = KeyboardType.Number, secure = true) }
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
