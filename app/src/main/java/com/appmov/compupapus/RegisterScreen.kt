package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
