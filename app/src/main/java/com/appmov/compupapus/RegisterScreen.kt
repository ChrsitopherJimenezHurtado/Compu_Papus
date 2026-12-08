package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.data.User
import com.appmov.compupapus.data.UserRepository

@Composable
fun RegisterScreen(
    message: String,
    onRegister: (User) -> Unit,
    onSocialLogin: (String) -> Unit = {},
) {
    var nombre by remember { mutableStateOf("") }
    var apellidoPaterno by remember { mutableStateOf("") }
    var apellidoMaterno by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var localError by remember { mutableStateOf("") }

    val context = LocalContext.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
        Text("Registro", color = Cyan, fontSize = 27.sp, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp, bottom = 5.dp))
        Text("Crea tu cuenta para continuar", color = Muted, fontSize = 13.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 16.dp))

        AppTextField("Nombre(s)", "Escribe tu nombre", value = nombre, onValueChange = { nombre = it })
        AppTextField("Apellido paterno", "Tu apellido paterno", value = apellidoPaterno, onValueChange = { apellidoPaterno = it })
        AppTextField("Apellido materno", "Tu apellido materno", value = apellidoMaterno, onValueChange = { apellidoMaterno = it })
        AppTextField("Correo", "nombre@correo.com", value = correo, onValueChange = { correo = it }, keyboard = KeyboardType.Email)
        AppTextField("Teléfono", "10 dígitos", value = telefono, onValueChange = { telefono = it }, keyboard = KeyboardType.Phone)
        AppTextField("Contraseña", "Mínimo 6 caracteres", value = contrasena, onValueChange = { contrasena = it }, secure = true)

        Spacer(Modifier.height(8.dp))
        PrimaryButton("Registrarme", {
            val result = UserRepository.registerUser(nombre, apellidoPaterno, apellidoMaterno, correo, telefono, contrasena)
            if (result.isSuccess) {
                onRegister(result.getOrThrow())
            } else {
                localError = result.exceptionOrNull()?.message ?: "Error al registrarse"
            }
        })

        val displayMessage = if (localError.isNotBlank()) localError else message
        if (displayMessage.isNotBlank()) {
            Text(displayMessage, color = if (localError.isNotBlank()) Color(0xFFFF5252) else Cyan, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
        }

        Spacer(Modifier.height(17.dp))
        Row(verticalAlignment = Alignment.CenterVertically) { HorizontalDivider(Modifier.weight(1f), color = Border); Text("  O entra con  ", color = Muted, fontSize = 12.sp); HorizontalDivider(Modifier.weight(1f), color = Border) }
        Spacer(Modifier.height(13.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            SocialButton("f", Color(0xFF1877F2), onClick = { SocialAuthManager.signInWithFacebook(context, onSocialLogin) })
            Spacer(Modifier.width(18.dp))
            SocialButton("G", Color(0xFFF4B400), onClick = { SocialAuthManager.signInWithGoogle(context, onSocialLogin) })
            Spacer(Modifier.width(18.dp))
            SocialButton("𝕏", White, onClick = { SocialAuthManager.signInWithX(context, onSocialLogin) })
        }
        Spacer(Modifier.height(22.dp))
    }
}

@Composable
fun SocialButton(label: String, tint: Color, onClick: () -> Unit = {}) {
    Surface(shape = CircleShape, color = Panel2, border = BorderStroke(1.dp, Border), modifier = Modifier.size(45.dp).clickable(onClick = onClick)) {
        Box(contentAlignment = Alignment.Center) { Text(label, color = tint, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
    }
}
