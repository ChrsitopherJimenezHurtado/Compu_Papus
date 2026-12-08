package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.ui.theme.CompuPapusTheme

data class CartItemData(
    val title: String,
    val subtitle: String,
    val price: Double,
    var quantity: Int,
    val imageName: String = "rtx3050",
)

@Composable
fun CarritoScreen(
    items: MutableList<CartItemData> = remember {
        mutableStateListOf(
            CartItemData(
                title = "MSI NVIDIA GeForce RTX 3050 VENTUS 2X 6G OC",
                subtitle = "Tarjeta de Video · 6GB GDDR6",
                price = 3299.00,
                quantity = 1,
                imageName = "rtx3050",
            ),
            CartItemData(
                title = "Tarjeta Madre ASUS PRIME B860M-K",
                subtitle = "Micro-ATX · DDR5",
                price = 2899.00,
                quantity = 1,
                imageName = "asus_b860m",
            ),
        )
    },
    metodoEntrega: String = "Recoger en tienda",
    onMetodoEntregaChange: (String) -> Unit = {},
    onBack: () -> Unit = {},
    onContinue: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var showMenu by remember { mutableStateOf(false) }

    val shippingCost = if (metodoEntrega == "Entrega a domicilio") 249.00 else 0.0
    val itemsTotal = items.sumOf { it.price * it.quantity }
    val totalAmount = itemsTotal + shippingCost
    val totalArticles = items.sumOf { it.quantity }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Top Bar within screen: Back arrow, "Mi carrito", MoreVert options menu
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Regresar",
                        tint = colorResource(R.color.textos),
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Mi carrito",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.textos),
                )
            }
            Box {
                IconButton(onClick = { showMenu = true }) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Opciones",
                        tint = colorResource(R.color.textos),
                    )
                }
                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = { showMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Limpiar carrito") },
                        onClick = {
                            items.clear()
                            showMenu = false
                        }
                    )
                }
            }
        }

        // Section Header: "Tu próxima actualización" and article count
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Tu próxima actualización",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.textos),
            )
            Text(
                text = "$totalArticles artículos",
                fontSize = 14.sp,
                color = colorResource(R.color.textos).copy(alpha = 0.7f),
            )
        }

        // Cart Items
        items.forEachIndexed { index, item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorResource(R.color.relleno),
                ),
                border = BorderStroke(1.dp, colorResource(R.color.trazo_tarjeta)),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        IconButton(
                            onClick = { items.removeAt(index) },
                            modifier = Modifier.size(24.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Eliminar",
                                tint = colorResource(R.color.textos).copy(alpha = 0.7f),
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        val context = LocalContext.current
                        val imageRes = remember(item.imageName) {
                            val resId = context.resources.getIdentifier(
                                item.imageName,
                                "drawable",
                                context.packageName,
                            )
                            if (resId != 0) resId else context.resources.getIdentifier(
                                "rtx3050",
                                "drawable",
                                context.packageName,
                            )
                        }

                        // Product Image / Thumbnail
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(colorResource(R.color.fondo)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                painter = painterResource(id = imageRes),
                                contentDescription = item.title,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp),
                                contentScale = ContentScale.Fit,
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.textos),
                                maxLines = 2,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = item.subtitle,
                                fontSize = 12.sp,
                                color = colorResource(R.color.textos).copy(alpha = 0.7f),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Price and Quantity controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "$%,.2f".format(item.price * item.quantity),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.titulos),
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            IconButton(
                                onClick = {
                                    if (item.quantity > 1) {
                                        items[index] = item.copy(quantity = item.quantity - 1)
                                    }
                                },
                                modifier = Modifier.size(32.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Remove,
                                    contentDescription = "Disminuir",
                                    tint = colorResource(R.color.textos),
                                )
                            }

                            Text(
                                text = item.quantity.toString(),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.textos),
                            )

                            IconButton(
                                onClick = {
                                    items[index] = item.copy(quantity = item.quantity + 1)
                                },
                                modifier = Modifier.size(32.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Aumentar",
                                    tint = colorResource(R.color.textos),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Método de Entrega: Recoger en tienda o Entrega a domicilio
        Text(
            text = "Método de entrega",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.textos),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Recoger en tienda
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onMetodoEntregaChange("Recoger en tienda") },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (metodoEntrega == "Recoger en tienda") colorResource(R.color.relleno) else colorResource(R.color.fondo),
                ),
                border = BorderStroke(1.dp, if (metodoEntrega == "Recoger en tienda") colorResource(R.color.titulos) else colorResource(R.color.trazo_tarjeta)),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Storefront,
                        contentDescription = "Tienda",
                        tint = colorResource(R.color.titulos),
                        modifier = Modifier.size(20.dp),
                    )
                    Column {
                        Text("Recoger en tienda", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = colorResource(R.color.textos))
                        Text("Gratis", fontSize = 10.sp, color = colorResource(R.color.textos).copy(alpha = 0.7f))
                    }
                }
            }

            // Entrega a domicilio
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onMetodoEntregaChange("Entrega a domicilio") },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (metodoEntrega == "Entrega a domicilio") colorResource(R.color.relleno) else colorResource(R.color.fondo),
                ),
                border = BorderStroke(1.dp, if (metodoEntrega == "Entrega a domicilio") colorResource(R.color.titulos) else colorResource(R.color.trazo_tarjeta)),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalShipping,
                        contentDescription = "Domicilio",
                        tint = colorResource(R.color.titulos),
                        modifier = Modifier.size(20.dp),
                    )
                    Column {
                        Text("A domicilio", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = colorResource(R.color.textos))
                        Text("$249.00", fontSize = 10.sp, color = colorResource(R.color.textos).copy(alpha = 0.7f))
                    }
                }
            }
        }

        // Total Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Total en MXN",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.textos),
            )
            Text(
                text = "$%,.2f".format(totalAmount),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.titulos),
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Continue Button -> Redirects to PaymentScreen
        Button(
            onClick = onContinue,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.boton_relleno),
            ),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "Continuar con la compra",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.textos),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Continuar",
                    tint = colorResource(R.color.textos),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCarritoScreen() {
    CompuPapusTheme {
        CarritoScreen()
    }
}
