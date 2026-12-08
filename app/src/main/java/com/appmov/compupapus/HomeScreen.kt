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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onBook: () -> Unit, onShop: (String) -> Unit) {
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
            Triple("Celular", "Reparación especializada", Icons.Default.Smartphone),
        )
        devices.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { (name, desc, icon) -> DeviceCard(name, desc, icon, { onShop(name) }, Modifier.weight(1f)) }
            }
            Spacer(Modifier.height(10.dp))
        }
        Spacer(Modifier.height(8.dp))
        SectionHeading("Componentes y soluciones", "Todo lo que tu equipo necesita")
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            ServiceTile("Componentes", "Procesadores y más", Icons.Default.Memory, { onShop("Accesorios") }, Modifier.weight(1f))
            ServiceTile("Protección", "Cuida tus equipos", Icons.Default.Security, { onShop("Protección") }, Modifier.weight(1f))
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
