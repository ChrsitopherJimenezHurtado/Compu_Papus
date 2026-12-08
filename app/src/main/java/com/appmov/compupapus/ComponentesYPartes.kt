package com.appmov.compupapus

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appmov.compupapus.data.Producto
import com.appmov.compupapus.ui.theme.componentes.TarjetaProducto
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

@Composable
fun ComponentesYPartesScreen(
    modifier: Modifier = Modifier,
    searchQuery: String = "",
    onProductClick: (Producto) -> Unit = {},
    onAddToCart: (Producto) -> Unit = {},
) {

    val productos = listOf(
        Producto(
            imagen = "rtx3050",
            nombre = "Tarjeta de Video MSI NVIDIA GeForce RTX 3050 VENTUS 2X 6G OC, 6GB 96-bit GDDR6, PCI Express x8 4.0",
            precio = "3,299.00",
        ),
        Producto(
            imagen = "asus_b860m",
            nombre = "Tarjeta Madre ASUS PRIME B860M-K, Micro-ATX, LGA 1851, Intel B860, 128GB DDR5",
            precio = "2,899.00",
        ),
        Producto(
            imagen = "ryzen5",
            nombre = "Procesador AMD Ryzen 5 5600G, 6 Núcleos, 12 Hilos, 3.9 GHz / 4.4 GHz con Gráficos Radeon",
            precio = "2,499.00",
        ),
        Producto(
            imagen = "ram_kingston",
            nombre = "Memoria RAM Kingston FURY Beast Black DDR4 16GB 3200MHz CL16",
            precio = "899.00",
        ),
        Producto(
            imagen = "ssd_nv2",
            nombre = "Unidad de Estado Sólido SSD Kingston NV2 1TB NVMe PCIe 4.0 M.2",
            precio = "1,199.00",
        ),
        Producto(
            imagen = "fuente_evga",
            nombre = "Fuente de Poder EVGA 500 W 80 PLUS White, Certificada",
            precio = "999.00",
        ),
        Producto(
            imagen = "gabinete_acteck",
            nombre = "Gabinete Gamer Acteck Edge Pro con Ventana de Acrílico y Ventiladores RGB Incluidos",
            precio = "1,299.00",
        ),
        Producto(
            imagen = "cooler_master",
            nombre = "Enfriamiento Líquido Cooler Master MasterLiquid ML240L V2 ARGB 240mm",
            precio = "1,799.00",
        ),
        Producto(
            imagen = "rtx4060",
            nombre = "Tarjeta de Video ASUS Dual GeForce RTX 4060 OC Edition 8GB GDDR6 DLSS 3",
            precio = "6,499.00",
        ),
        Producto(
            imagen = "ryzen7_5700x",
            nombre = "Procesador AMD Ryzen 7 5700X, 8 Núcleos, 16 Hilos, 3.4 GHz / 4.6 GHz",
            precio = "3,899.00",
        ),
        Producto(
            imagen = "intel_i5_13400",
            nombre = "Procesador Intel Core i5-13400F, 10 Núcleos (6P+4E), hasta 4.6 GHz LGA1700",
            precio = "4,199.00",
        ),
        Producto(
            imagen = "mother_b550",
            nombre = "Tarjeta Madre Gigabyte B550M DS3H AC, Micro-ATX, AM4, Dual M.2, WiFi + Bluetooth",
            precio = "2,199.00",
        ),
        Producto(
            imagen = "mother_z790",
            nombre = "Tarjeta Madre MSI MAG Z790 TOMAHAWK WIFI, ATX, LGA1700, DDR5 7200MHz",
            precio = "5,499.00",
        ),
        Producto(
            imagen = "ram_corsair_ddr5",
            nombre = "Memoria RAM Corsair Vengeance DDR5 32GB (2x16GB) 6000MHz CL36 Expo & XMP",
            precio = "2,399.00",
        ),
        Producto(
            imagen = "ram_xpg",
            nombre = "Memoria RAM XPG Spectrix D50 RGB DDR4 16GB (2x8GB) 3200MHz Tungsteno",
            precio = "1,099.00",
        ),
        Producto(
            imagen = "ssd_samsung_980",
            nombre = "Unidad SSD NVMe M.2 Samsung 980 PRO 1TB PCIe 4.0 Lectura 7000MB/s",
            precio = "1,899.00",
        ),
        Producto(
            imagen = "ssd_crucial_p3",
            nombre = "Unidad SSD Crucial P3 2TB NVMe PCIe 3.0 M.2 2280 hasta 3500MB/s",
            precio = "2,299.00",
        ),
        Producto(
            imagen = "hdd_seagate",
            nombre = "Disco Duro Interno Seagate BarraCuda 2TB 3.5\" SATA 6Gb/s 7200RPM 256MB Cache",
            precio = "1,149.00",
        ),
        Producto(
            imagen = "fuente_corsair_750",
            nombre = "Fuente de Poder Corsair RM750e 750W 80 PLUS Gold Completamente Modular ATX 3.0",
            precio = "2,199.00",
        ),
        Producto(
            imagen = "fuente_coolermaster_650",
            nombre = "Fuente de Poder Cooler Master MWE Bronze 650W V2 80 PLUS Bronze",
            precio = "1,399.00",
        ),
        Producto(
            imagen = "gabinete_nzxt",
            nombre = "Gabinete NZXT H5 Flow Compact ATX Mid-Tower con Panel Frontal Perforado",
            precio = "1,899.00",
        ),
        Producto(
            imagen = "gabinete_corsair_4000d",
            nombre = "Gabinete Corsair 4000D Airflow Tempered Glass Mid-Tower ATX Negro",
            precio = "2,099.00",
        ),
        Producto(
            imagen = "disipador_noctua",
            nombre = "Disipador de Aire Noctua NH-D15 chromax.black para CPU de Doble Torre",
            precio = "2,499.00",
        ),
        Producto(
            imagen = "pasta_thermalgrizzly",
            nombre = "Pasta Térmica Thermal Grizzly Kryonaut 1g de Alto Rendimiento para CPU/GPU",
            precio = "299.00",
        ),
        Producto(
            imagen = "fan_corsair_rgb",
            nombre = "Kit de 3 Ventiladores Corsair LL120 RGB 120mm Dual Light Loop con Node PRO",
            precio = "1,999.00",
        ),
        Producto(
            imagen = "regulador_koblenz",
            nombre = "No-Break / UPS Regulador Koblenz 900VA / 480W con 8 Contactos y Pantalla LCD",
            precio = "1,599.00",
        ),
        Producto(
            imagen = "tarjeta_wifi_tp",
            nombre = "Tarjeta de Red PCIe Wi-Fi 6E TP-Link Archer TXE75E Tri-Banda AXE5400 Bluetooth 5.2",
            precio = "999.00",
        ),
        Producto(
            imagen = "capturadora_elgato",
            nombre = "Capturadora de Video Elgato Cam Link 4K USB 3.0 para Transmisión en Vivo",
            precio = "2,399.00",
        ),
    )

    val filteredProductos = remember(searchQuery, productos) {
        if (searchQuery.isBlank()) {
            productos
        } else {
            productos.filter { it.nombre.contains(searchQuery, ignoreCase = true) }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.fondo)),
    ) {
        // zona de titulo
        Row(
            modifier = Modifier.padding(top = 20.dp, start = 20.dp, end = 20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = if (searchQuery.isBlank()) "Componentes y Partes" else "Resultados para \"$searchQuery\"",
                fontSize = 24.sp,
                color = colorResource(R.color.titulos),
                fontWeight = FontWeight.Bold,
            )
        }

        Text(
            modifier = Modifier.padding(start = 20.dp, top = 5.dp),
            text = "Encuentra lo que necesitas para tu equipo",
            fontSize = 15.sp,
            color = colorResource(R.color.textos),
            fontWeight = FontWeight.Bold,
        )

        Text(
            modifier = Modifier.padding(start = 20.dp, top = 5.dp),
            text = "${filteredProductos.size} Productos encontrados",
            fontSize = 15.sp,
            color = colorResource(R.color.textos),
            fontWeight = FontWeight.Bold,
        )
        // Fin de zona de titulo


        // Aqui las tarjetas
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
        ) {

            items(filteredProductos) { producto ->

                TarjetaProducto(
                    producto = producto,
                    onClick = { onProductClick(producto) },
                    onAddToCart = { onAddToCart(producto) },
                )

            }
        }
    }
}

@Preview (showBackground = true)
@Composable
fun PreviewTarjetaProductos(){
    ComponentesYPartesScreen()
}
