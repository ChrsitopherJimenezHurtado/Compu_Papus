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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.ui.theme.CompuPapusTheme
import com.appmov.compupapus.ui.theme.componentes.BarraInferior
import com.appmov.compupapus.ui.theme.componentes.BarraSuperior
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Menú Hamburguesa mejorado con ModalNavigationDrawer de Material 3,
 * diseño moderno en modo oscuro con acentos cian y tarjetas estilizadas.
 */
@Composable
fun MenuHamburguesaDrawer(
    drawerState: DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed),
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
    onNavigate: (String) -> Unit = {},
    content: @Composable () -> Unit
) {
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = colorResource(R.color.fondo),
                drawerContentColor = colorResource(R.color.textos),
                modifier = Modifier.width(320.dp)
            ) {
                MenuHamburguesaContent(
                    onClose = {
                        coroutineScope.launch { drawerState.close() }
                    },
                    onItemClick = { route ->
                        coroutineScope.launch { drawerState.close() }
                        onNavigate(route)
                    }
                )
            }
        }
    ) {
        content()
    }
}

@Composable
fun MenuHamburguesaScreen() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Open)
    val coroutineScope = rememberCoroutineScope()

    MenuHamburguesaDrawer(
        drawerState = drawerState,
        coroutineScope = coroutineScope,
        onNavigate = {}
    ) {
        Scaffold(
            topBar = {
                BarraSuperior()
            },
            bottomBar = {
                BarraInferior()
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(colorResource(R.color.fondo)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(colorResource(R.color.boton_relleno).copy(alpha = 0.5f))
                            .border(2.dp, colorResource(R.color.titulos), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menú",
                            tint = colorResource(R.color.titulos),
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Menú Hamburguesa Activo",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.textos)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Desliza desde el borde izquierdo o pulsa el botón superior para abrir el menú de navegación.",
                        fontSize = 14.sp,
                        color = colorResource(R.color.textos).copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = {
                            coroutineScope.launch { drawerState.open() }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(R.color.titulos)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Abrir Menú Lateral",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF080C16)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MenuHamburguesaContent(
    onClose: () -> Unit = {},
    onItemClick: (String) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header: Logo, Título, Estado y botón Cerrar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    colorResource(R.color.boton_relleno),
                                    colorResource(R.color.titulos).copy(alpha = 0.4f)
                                )
                            )
                        )
                        .border(1.dp, colorResource(R.color.titulos).copy(alpha = 0.5f), RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Computer,
                        contentDescription = "Logo",
                        tint = colorResource(R.color.titulos),
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = "CompuPapus",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.textos)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF10B981))
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Soporte Técnico Activo",
                            fontSize = 11.sp,
                            color = colorResource(R.color.textos).copy(alpha = 0.7f)
                        )
                    }
                }
            }

            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(36.dp)
                    .background(colorResource(R.color.relleno), CircleShape)
                    .border(1.dp, colorResource(R.color.trazo_tarjeta), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Cerrar",
                    tint = colorResource(R.color.textos),
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
        HorizontalDivider(color = colorResource(R.color.trazo_tarjeta), thickness = 1.dp)
        Spacer(modifier = Modifier.height(18.dp))

        // Sección: Navegación Principal
        MenuSectionHeader(title = "NAVEGACIÓN PRINCIPAL")
        Spacer(modifier = Modifier.height(8.dp))

        MenuItemRow(
            icon = Icons.Default.Home,
            title = "Inicio / Dashboard",
            onClick = { onItemClick("home") }
        )
        MenuItemRow(
            icon = Icons.Default.Storefront,
            title = "Catálogo de repuestos",
            onClick = { onItemClick("catalogo") }
        )
        MenuItemRow(
            icon = Icons.Default.Build,
            title = "Solicitar mantenimiento",
            isSelected = true,
            onClick = { onItemClick("mantenimiento") }
        )
        MenuItemRow(
            icon = Icons.Default.CalendarMonth,
            title = "Mis Citas Técnicas",
            badgeText = "1",
            onClick = { onItemClick("citas") }
        )
        MenuItemRow(
            icon = Icons.Default.Computer,
            title = "Equipos en reparación",
            badgeText = "2",
            onClick = { onItemClick("equipos") }
        )
        MenuItemRow(
            icon = Icons.Default.Description,
            title = "Cotizaciones y tarifas",
            onClick = { onItemClick("cotizaciones") }
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = colorResource(R.color.trazo_tarjeta), thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // Sección: Filtrar por Estado
        MenuSectionHeader(title = "ESTADOS DE SERVICIO")
        Spacer(modifier = Modifier.height(8.dp))

        MenuItemRow(
            icon = Icons.Default.Schedule,
            title = "En diagnóstico",
            badgeText = "3",
            onClick = { onItemClick("diagnostico") }
        )
        MenuItemRow(
            icon = Icons.Default.BuildCircle,
            title = "En reparación",
            badgeText = "1",
            onClick = { onItemClick("reparacion") }
        )
        MenuItemRow(
            icon = Icons.Default.CheckCircle,
            title = "Listos para entrega",
            badgeText = "5",
            onClick = { onItemClick("listos") }
        )
        MenuItemRow(
            icon = Icons.Default.VerifiedUser,
            title = "Garantías y soporte",
            badgeText = "0",
            onClick = { onItemClick("garantias") }
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = colorResource(R.color.trazo_tarjeta), thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // Sección: Cuenta y Configuración
        MenuSectionHeader(title = "CUENTA Y AJUSTES")
        Spacer(modifier = Modifier.height(8.dp))

        MenuItemRow(
            icon = Icons.Default.AccountBox,
            title = "Mi perfil de usuario",
            onClick = { onItemClick("perfil") }
        )
        MenuItemRow(
            icon = Icons.Default.Settings,
            title = "Configuración",
            onClick = { onItemClick("configuracion") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tarjeta de Soporte WhatsApp
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = colorResource(R.color.relleno)),
            border = BorderStroke(1.dp, colorResource(R.color.trazo_tarjeta))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(colorResource(R.color.boton_relleno).copy(alpha = 0.4f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.HeadsetMic,
                            contentDescription = "Ayuda",
                            tint = colorResource(R.color.titulos),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "¿Ayuda directa?",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.textos)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "WhatsApp técnico",
                            fontSize = 12.sp,
                            color = colorResource(R.color.textos).copy(alpha = 0.6f)
                        )
                    }
                }

                Button(
                    onClick = { onItemClick("whatsapp") },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(R.color.titulos)
                    ),
                    shape = RoundedCornerShape(50.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Chat",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF080C16)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Ir",
                            tint = Color(0xFF080C16),
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Versión de la app
        Text(
            text = "CompuPapus v1.0.0 • Soporte y Tienda",
            fontSize = 11.sp,
            color = colorResource(R.color.textos).copy(alpha = 0.4f),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun MenuSectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = colorResource(R.color.titulos).copy(alpha = 0.8f),
        letterSpacing = 1.2.sp
    )
}

@Composable
fun MenuItemRow(
    icon: ImageVector,
    title: String,
    badgeText: String? = null,
    isSelected: Boolean = false,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) colorResource(R.color.boton_relleno).copy(alpha = 0.5f) else Color.Transparent
    val borderColor = if (isSelected) colorResource(R.color.titulos).copy(alpha = 0.4f) else Color.Transparent

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        if (isSelected) colorResource(R.color.titulos).copy(alpha = 0.2f)
                        else colorResource(R.color.relleno)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isSelected) colorResource(R.color.titulos) else colorResource(R.color.textos).copy(alpha = 0.8f),
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                color = if (isSelected) colorResource(R.color.titulos) else colorResource(R.color.textos)
            )
        }

        if (badgeText != null) {
            Box(
                modifier = Modifier
                    .height(22.dp)
                    .defaultMinSize(minWidth = 22.dp)
                    .clip(CircleShape)
                    .background(colorResource(R.color.boton_relleno))
                    .padding(horizontal = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = badgeText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.textos)
                )
            }
        }
    }
}

// Preview de pantalla y menú
@Preview(showBackground = true)
@Composable
fun PreviewMenuHamburguesaScreen() {
    CompuPapusTheme {
        MenuHamburguesaScreen()
    }
}
