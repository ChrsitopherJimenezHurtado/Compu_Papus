package com.appmov.compupapus

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.ui.theme.CompuPapusTheme
import com.appmov.compupapus.data.Producto
import androidx.compose.foundation.Image
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale

@Composable
fun MostrarProductoScreen(
    producto: Producto? = null,
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onAddToCart: (Producto, Int) -> Unit = { _, _ -> }
) {
    var cantidad by remember { mutableStateOf(1) }
    val currentProducto = producto ?: Producto(
        imagen = "rtx3050",
        nombre = "MSI NVIDIA GeForce RTX 3050 VENTUS 2X 6G OC",
        precio = "3,299.00"
    )

    val context = LocalContext.current
    val imageRes = remember(currentProducto.imagen) {
        val resId = context.resources.getIdentifier(
            currentProducto.imagen,
            "drawable",
            context.packageName
        )
        if (resId != 0) resId else context.resources.getIdentifier(
            "rtx3050",
            "drawable",
            context.packageName
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo))
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header: Back arrow + "Detalle del producto"
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Regresar",
                    tint = colorResource(R.color.textos)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Detalle del producto",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.textos)
            )
        }

        // Product Image Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorResource(R.color.relleno)
            ),
            border = BorderStroke(1.dp, colorResource(R.color.trazo_tarjeta))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = currentProducto.nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }
        }

        // Product Title
        Text(
            text = currentProducto.nombre,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.textos),
            lineHeight = 22.sp
        )

        // Price Row
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "$${currentProducto.precio}",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.titulos)
            )
            Text(
                text = "MXN",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colorResource(R.color.textos).copy(alpha = 0.8f),
                modifier = Modifier.padding(bottom = 3.dp)
            )
        }

        // Specs Row (3 cards)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SpecCard(
                modifier = Modifier.weight(1f),
                title = "Garantía",
                subtitle = "1 año directo"
            )
            SpecCard(
                modifier = Modifier.weight(1f),
                title = "Envío",
                subtitle = "A todo el país"
            )
            SpecCard(
                modifier = Modifier.weight(1f),
                title = "Stock",
                subtitle = "Disponible"
            )
        }

        // Quantity Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Cantidad",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = colorResource(R.color.textos)
            )

            // Quantity selector pill
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50.dp))
                    .background(colorResource(R.color.relleno))
                    .border(1.dp, colorResource(R.color.trazo_tarjeta), RoundedCornerShape(50.dp))
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { if (cantidad > 1) cantidad-- },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Disminuir",
                        tint = colorResource(R.color.textos),
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = cantidad.toString(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.textos),
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
                IconButton(
                    onClick = { cantidad++ },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Aumentar",
                        tint = colorResource(R.color.textos),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // Store Pickup Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorResource(R.color.relleno)
            ),
            border = BorderStroke(1.dp, colorResource(R.color.trazo_tarjeta))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Storefront,
                    contentDescription = "Tienda",
                    tint = colorResource(R.color.titulos),
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Recoge en tienda sin costo",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.textos)
                    )
                    Text(
                        text = "Elige esta opción al realizar tu compra.",
                        fontSize = 12.sp,
                        color = colorResource(R.color.textos).copy(alpha = 0.6f)
                    )
                }
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Ver más",
                    tint = colorResource(R.color.textos).copy(alpha = 0.6f)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Add to Cart Button
        Button(
            onClick = { onAddToCart(currentProducto, cantidad) },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.boton_relleno)
            )
        ) {
            Text(
                text = "Añadir al carrito",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.textos)
            )
        }
    }
}

@Composable
fun SpecCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.relleno)
        ),
        border = BorderStroke(1.dp, colorResource(R.color.trazo_tarjeta))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.textos)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = colorResource(R.color.textos).copy(alpha = 0.6f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMostrarProducto() {
    CompuPapusTheme {
        MostrarProductoScreen()
    }
}
