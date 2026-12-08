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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CheckoutScreen(
    selectedMethod: String,
    onMethod: (String) -> Unit,
    selectedPickup: String,
    onPickup: (String) -> Unit,
    onAddCard: () -> Unit,
    onContinue: () -> Unit,
    items: List<CartItemData> = emptyList(),
    selectedDevice: String = "Laptop",
    isCartCheckout: Boolean = false
) {
    val diagnosisPrice = when (selectedDevice) {
        "Computadora" -> 599.00
        "Tablet" -> 399.00
        "Celular" -> 349.00
        "Accesorios", "Protección" -> 299.00
        else -> 499.00 // Laptop
    }

    val subtotal = if (isCartCheckout) items.sumOf { it.price * it.quantity } else diagnosisPrice
    val shippingCost = if (selectedPickup.contains("domicilio", ignoreCase = true) || selectedPickup.contains("recolección", ignoreCase = true)) 249.00 else 0.0
    val total = subtotal + shippingCost

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
        Text("Revisa tu pedido", color = Cyan, fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 5.dp, bottom = 12.dp))
        SectionCard("Detalle de compra") {
            if (isCartCheckout && items.isNotEmpty()) {
                items.forEach { item ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                        Column(Modifier.weight(1f)) {
                            Text(item.title, color = White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1)
                            Text("Cantidad: ${item.quantity}", color = Muted, fontSize = 11.sp)
                        }
                        Text("$%,.2f".format(item.price * item.quantity), color = White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    }
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Devices, contentDescription = null, tint = Cyan, modifier = Modifier.size(37.dp))
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Diagnóstico y reparación: $selectedDevice", color = White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Text("Servicio técnico especializado", color = Muted, fontSize = 11.sp)
                    }
                    Text("$%,.2f".format(diagnosisPrice), color = White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        SectionCard("Entrega o recolección") {
            SelectableRow("Recolección a domicilio", "Pasamos por tu equipo · $249.00", selectedPickup == "Recolección a domicilio") { onPickup("Recolección a domicilio") }
            SelectableRow("Recoger en sucursal", "Sin costo · listo en 2–3 días", selectedPickup == "Recoger en sucursal") { onPickup("Recoger en sucursal") }
        }
        Spacer(Modifier.height(12.dp))
        SectionCard("Forma de pago") {
            SelectableRow("Tarjeta de crédito", "Visa, Mastercard o Amex", selectedMethod == "Tarjeta de crédito") { onMethod("Tarjeta de crédito") }
            SelectableRow("Tarjeta de débito", "Pago seguro con tarjeta", selectedMethod == "Tarjeta de débito") { onMethod("Tarjeta de débito") }
            SelectableRow("Pago en efectivo", "Genera una referencia de pago", selectedMethod == "Pago en efectivo") { onMethod("Pago en efectivo") }
            Text("＋ Añadir tarjeta", color = Cyan, fontSize = 12.sp, modifier = Modifier.clickable(onClick = onAddCard).padding(top = 10.dp))
        }
        Spacer(Modifier.height(12.dp))
        SummaryCard(subtotal, shippingCost, total)
        Spacer(Modifier.height(14.dp))
        PrimaryButton("Continuar al pago", onContinue)
        Row(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 16.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Security, contentDescription = null, tint = Cyan, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(5.dp))
            Text("Pago protegido y encriptado", color = Muted, fontSize = 10.sp)
        }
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
fun SummaryCard(subtotal: Double, shippingCost: Double, total: Double) {
    SectionCard("Resumen de compra") {
        SummaryLineRow("Productos y servicio", "$%,.2f".format(subtotal), false)
        SummaryLineRow("Envío / Recolección", if (shippingCost > 0) "$%,.2f".format(shippingCost) else "Gratis", false)
        HorizontalDivider(color = Border, modifier = Modifier.padding(vertical = 8.dp))
        SummaryLineRow("Total", "$%,.2f".format(total), highlight = true)
    }
}
