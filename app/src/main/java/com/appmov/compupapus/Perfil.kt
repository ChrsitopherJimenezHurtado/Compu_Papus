package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.ui.theme.componentes.BarraInferior

@Composable
fun PerfilScreen() {
    Scaffold(
        topBar = {
            ProfileTopBar()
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
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Avatar placeholder
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(colorResource(R.color.relleno))
                    .border(BorderStroke(2.dp, colorResource(R.color.titulos)), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Avatar",
                    tint = colorResource(R.color.titulos),
                    modifier = Modifier.size(50.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Nombre Apellido
            Text(
                text = "Nombre Apellido",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.textos)
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Correo
            Text(
                text = "correo@ejemplo.com",
                fontSize = 14.sp,
                color = colorResource(R.color.textos).copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Boton Editar Información
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.boton_relleno)
                ),
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier.height(40.dp)
            ) {
                Text(
                    text = "Editar Información",
                    fontSize = 14.sp,
                    color = colorResource(R.color.textos)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // MI CUENTA label
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.Start
            ) {
                Text(
                    text = "MI CUENTA",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.textos).copy(alpha = 0.6f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Card container for menu items
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorResource(R.color.relleno)
                ),
                border = BorderStroke(1.dp, colorResource(R.color.trazo_tarjeta))
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    PerfilMenuItem(
                        icon = Icons.Default.CalendarMonth,
                        title = "Historial de citas",
                        subtitle = "Tus servicios de mantenimiento",
                        onClick = {}
                    )
                    PerfilMenuItem(
                        icon = Icons.Default.ShoppingBag,
                        title = "Mis pedidos / Rastrear pedido",
                        subtitle = "Sigue tus compras en tiempo real",
                        onClick = {}
                    )
                    PerfilMenuItem(
                        icon = Icons.Default.Computer,
                        title = "Equipos registrados",
                        subtitle = "Todo sobre tus equipos",
                        onClick = {}
                    )
                    PerfilMenuItem(
                        icon = Icons.Default.CreditCard,
                        title = "Métodos de pago",
                        subtitle = "Administra tus tarjetas",
                        onClick = {}
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Cerrar Sesión Button
            OutlinedButton(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(50.dp),
                border = BorderStroke(1.dp, colorResource(R.color.trazo_tarjeta)),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = colorResource(R.color.titulos)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Logout,
                    contentDescription = "Cerrar Sesión",
                    tint = colorResource(R.color.titulos)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Cerrar Sesión",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.titulos)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ProfileTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorResource(R.color.fondo))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "Mi Perfil",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.textos),
            modifier = Modifier.align(Alignment.Center)
        )
        IconButton(
            onClick = {},
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Configuración",
                tint = colorResource(R.color.titulos)
            )
        }
    }
}

@Composable
fun PerfilMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = colorResource(R.color.titulos),
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.textos)
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = colorResource(R.color.textos).copy(alpha = 0.6f)
            )
        }
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "Ver más",
            tint = colorResource(R.color.textos).copy(alpha = 0.6f),
            modifier = Modifier.size(20.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPerfil() {
    PerfilScreen()
}
