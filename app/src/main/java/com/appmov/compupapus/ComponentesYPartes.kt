package com.appmov.compupapus

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.data.Producto
import com.appmov.compupapus.ui.theme.componentes.BarraInferior
import com.appmov.compupapus.ui.theme.componentes.BarraSuperior
import com.appmov.compupapus.ui.theme.componentes.TarjetaProducto
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

@Composable
fun ComponentesYPartesScreen() {

    // lista de citas Solo para muestra
    val productos = listOf(
        Producto(
            imagen = "rtx3050",
            nombre = "Tarjeta de Video MSI NVIDIA GeForce RTX 3050 VENTUS 2X 6G OC, 6GB 96-bit GDDR6, PCI Express x8 4.0, Mín. 550W",
            precio = "3,299.00"
        ),
        Producto(
            imagen = "asus_b860m",
            nombre = "Tarjeta Madre ASUS PRIME B860M-K, Micro-ATX, LGA 1851, Intel B860, 128GB DDR5, HDMI/DP para Intel",
            precio = "2,899.00"
        )
    )

    Scaffold(
        topBar = {
            BarraSuperior()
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
        ) {
            // zona de titulo
            Row(
                modifier = Modifier.padding(top = 20.dp, start = 20.dp, end = 20.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Componentes y Partes",
                    fontSize = 30.sp,
                    color = colorResource(R.color.titulos),
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                modifier = Modifier.padding(start = 20.dp, top = 5.dp),
                text = "Encuentra lo que necesitas para tu equipo",
                fontSize = 15.sp,
                color = colorResource(R.color.textos),
                fontWeight = FontWeight.Bold
            )

            Text(
                modifier = Modifier.padding(start = 20.dp, top = 5.dp),
                // Numero de productos
                text = "${productos.size} Productos",
                fontSize = 15.sp,
                color = colorResource(R.color.textos),
                fontWeight = FontWeight.Bold
            )
            // Fin de zona de titulo


            // Aqui las tarjetas
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {

                items(productos) { producto ->

                    TarjetaProducto(
                        producto = producto
                    )

                }
            }
        }
    }
}

@Preview (showBackground = true)
@Composable
fun PreviewTarjetaProductos(){
    ComponentesYPartesScreen()
}