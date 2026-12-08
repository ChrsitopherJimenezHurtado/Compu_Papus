package com.appmov.compupapus.ui.theme.componentes

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.IconButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import com.appmov.compupapus.MainActivity
import com.appmov.compupapus.R
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun BarraSuperior(
    showSearch: Boolean = true,
    onMenuClick: (() -> Unit)? = null,
    onCartClick: (() -> Unit)? = null,
    onSearch: ((String) -> Unit)? = null
) {
    val context = LocalContext.current
    var busqueda by remember { mutableStateOf("") }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                colorResource(R.color.fondo),
            )
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // boton del menu (3 rayitas) -> Lleva a Menu_Hamburguesa
        IconButton(
            onClick = {
                if (onMenuClick != null) {
                    onMenuClick()
                } else {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        putExtra("TARGET_SCREEN", "MENU")
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    context.startActivity(intent)
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Menú",
                tint = colorResource(R.color.iconos),
                modifier = Modifier
                    .size(30.dp)
            )
        }
        // campo de busqueda
        if (showSearch) {
            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 10.dp, end = 10.dp)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused) {
                            busqueda = ""
                        }
                    },
                shape = RoundedCornerShape(20.dp),
                placeholder = {
                    Text("Buscar producto...", color = colorResource(R.color.textos))
                },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = colorResource(R.color.iconos),
                    unfocusedBorderColor = colorResource(R.color.iconos)
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        if (onSearch != null) {
                            onSearch(busqueda)
                        } else {
                            val intent = Intent(context, MainActivity::class.java).apply {
                                putExtra("TARGET_SCREEN", "TIENDA")
                                putExtra("SEARCH_QUERY", busqueda)
                                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                            }
                            context.startActivity(intent)
                        }
                    }
                ),
                leadingIcon = {
                    IconButton(
                        onClick = {
                            if (onSearch != null) {
                                onSearch(busqueda)
                            } else {
                                val intent = Intent(context, MainActivity::class.java).apply {
                                    putExtra("TARGET_SCREEN", "TIENDA")
                                    putExtra("SEARCH_QUERY", busqueda)
                                    flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                                }
                                context.startActivity(intent)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar"
                        )
                    }
                }
            )
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }
        // boton de carrito -> Lleva a Carrito
        IconButton(
            onClick = {
                if (onCartClick != null) {
                    onCartClick()
                } else {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        putExtra("TARGET_SCREEN", "CARRITO")
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    context.startActivity(intent)
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = "Carrito",
                tint = colorResource(R.color.iconos),
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBarraSuperior() {
    BarraSuperior()
}
