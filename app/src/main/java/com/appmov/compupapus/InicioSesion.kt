package com.appmov.compupapus

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.data.User
import com.appmov.compupapus.data.UserRepository

@Composable
fun InicioSesionScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: (User) -> Unit = {},
    onSocialLogin: (String) -> Unit = {},
    onRegisterClick: () -> Unit = {},
) {
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp),
    ) {
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Iniciar Sesión",
            color = Cyan,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp, bottom = 5.dp),
        )
        Text(
            text = "Ingresa tus datos para continuar",
            color = Muted,
            fontSize = 13.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 20.dp),
        )

        AppTextField(
            label = "Correo electrónico",
            placeholder = "nombre@correo.com",
            value = correo,
            onValueChange = { correo = it },
            keyboard = KeyboardType.Email,
        )

        AppTextField(
            label = "Contraseña",
            placeholder = "••••••••",
            value = contrasena,
            onValueChange = { contrasena = it },
            secure = true,
        )

        Spacer(Modifier.height(10.dp))

        PrimaryButton(
            text = "Iniciar Sesión",
            onClick = {
                val result = UserRepository.loginUser(correo, contrasena)
                if (result.isSuccess) {
                    onLoginSuccess(result.getOrThrow())
                } else {
                    loginError = result.exceptionOrNull()?.message ?: "Correo o contraseña incorrectos"
                }
            },
        )

        if (loginError.isNotBlank()) {
            Text(
                text = loginError,
                color = Color(0xFFFF5252),
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            HorizontalDivider(Modifier.weight(1f), color = Border)
            Text("  O entra con  ", color = Muted, fontSize = 12.sp)
            HorizontalDivider(Modifier.weight(1f), color = Border)
        }

        Spacer(Modifier.height(16.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            SocialButton("f", Color(0xFF1877F2), onClick = { SocialAuthManager.signInWithFacebook(context, onSocialLogin) })
            Spacer(Modifier.width(18.dp))
            SocialButton("G", Color(0xFFF4B400), onClick = { SocialAuthManager.signInWithGoogle(context, onSocialLogin) })
            Spacer(Modifier.width(18.dp))
            SocialButton("𝕏", White, onClick = { SocialAuthManager.signInWithX(context, onSocialLogin) })
        }

        Spacer(Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("¿No tienes cuenta? ", color = Muted, fontSize = 13.sp)
            Text(
                text = "Regístrate aquí",
                color = Cyan,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onRegisterClick() },
            )
        }

        Spacer(Modifier.height(22.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewInicioSesion() {
    InicioSesionScreen()
}
