package com.appmov.compupapus.ui.theme.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.R
import com.appmov.compupapus.data.Producto
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.runtime.remember
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun TarjetaProducto(
    producto: Producto,
    onClick: () -> Unit = {},
    onAddToCart: () -> Unit = {}
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(290.dp)
            .padding(4.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.relleno),
            contentColor = colorResource(R.color.textos)
        ),
        border = BorderStroke(
            1.dp,
            colorResource(R.color.trazo_tarjeta)
        )
    ) {
        // Columna de elementos
        Column(
            modifier = Modifier.padding(top = 3.dp, start = 3.dp, end = 3.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            // Aqui la imagen
            val context = LocalContext.current

            val imageRes = remember(producto.imagen) {
                val resId = context.resources.getIdentifier(
                    producto.imagen,
                    "drawable",
                    context.packageName
                )
                if (resId != 0) resId else context.resources.getIdentifier(
                    "rtx3050",
                    "drawable",
                    context.packageName
                )
            }

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = producto.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(10.dp))
            // Nombre
            Text(
                modifier = Modifier.padding(start = 10.dp),
                text = producto.nombre,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                color = colorResource(R.color.textos)
            )

            Spacer(modifier = Modifier.height(5.dp))

            // Precio
            Text(
                modifier = Modifier.padding(start = 10.dp, top = 10.dp, bottom = 5.dp),
                text = "$${producto.precio}",
                color = colorResource(R.color.titulos),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onAddToCart,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.boton_relleno)
                )
            ) {
                Text("Añadir al carrito")
            }

            Spacer(modifier = Modifier.height(10.dp))

        }
    }
}