package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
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
fun PaymentScreen(
    method: String,
    card: String,
    onMethod: (String) -> Unit,
    onAddCard: () -> Unit,
    onFinish: () -> Unit,
    showSummaryAndPayButton: Boolean = true,
    subtotal: Double = 3499.00,
    shippingCost: Double = 249.00
) {
    val total = subtotal + shippingCost

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
        Text("Elige cómo quieres pagar", color = Cyan, fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.padding(top = 7.dp, bottom = 5.dp))
        Text("Selecciona un método para completar tu compra.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(bottom = 14.dp))
        SectionCard("Métodos disponibles") {
            SelectableRow("Tarjeta de crédito", card, method == "Tarjeta de crédito") { onMethod("Tarjeta de crédito") }
            SelectableRow("Tarjeta de débito", "Visa o Mastercard", method == "Tarjeta de débito") { onMethod("Tarjeta de débito") }
            SelectableRow("PayPal", "Paga con tu cuenta PayPal", method == "PayPal") { onMethod("PayPal") }
            SelectableRow("Efectivo en tienda", "OXXO · referencia válida por 3 días", method == "Efectivo en tienda") { onMethod("Efectivo en tienda") }
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = onAddCard, modifier = Modifier.fillMaxWidth().height(50.dp), border = BorderStroke(1.dp, Cyan), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Cyan)) {
            Icon(Icons.Default.CreditCard, contentDescription = null); Spacer(Modifier.width(8.dp)); Text("Añadir una tarjeta nueva")
        }

        if (showSummaryAndPayButton) {
            Spacer(Modifier.height(12.dp))
            SectionCard("Resumen de compra") {
                SummaryLineRow("Productos y servicio", "$%,.2f".format(subtotal), false)
                SummaryLineRow("Envío", if (shippingCost > 0) "$%,.2f".format(shippingCost) else "Gratis", false)
                HorizontalDivider(color = Border, modifier = Modifier.padding(vertical = 8.dp))
                SummaryLineRow("Total a pagar", "$%,.2f".format(total), highlight = true)
            }
            Spacer(Modifier.height(13.dp))
            PrimaryButton("Pagar $%,.2f".format(total), onFinish)
        }

        Row(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 16.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Security, contentDescription = null, tint = Cyan, modifier = Modifier.size(14.dp)); Spacer(Modifier.width(5.dp)); Text("Pago protegido y encriptado", color = Muted, fontSize = 10.sp)
        }
    }
}
