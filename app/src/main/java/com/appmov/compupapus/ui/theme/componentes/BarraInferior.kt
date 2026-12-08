package com.appmov.compupapus.ui.theme.componentes
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.appmov.compupapus.MainActivity
import com.appmov.compupapus.R


@Composable
fun BarraInferior(
    onHomeClick: (() -> Unit)? = null,
    onReparacionesClick: (() -> Unit)? = null,
    onTiendaClick: (() -> Unit)? = null,
    onCitasClick: (() -> Unit)? = null,
    onCuentaClick: (() -> Unit)? = null
){
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                colorResource(R.color.fondo),
            )
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        // boton home (casita)
        IconButton(
            onClick = {
                if (onHomeClick != null) {
                    onHomeClick()
                } else {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    context.startActivity(intent)
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Inicio",
                tint = colorResource(R.color.iconos),
                modifier = Modifier
                    .size(35.dp)
            )
        }

        Spacer(modifier = Modifier.size(15.dp))
        // boton reparaciones
        IconButton(
            onClick = {
                if (onReparacionesClick != null) {
                    onReparacionesClick()
                } else {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        putExtra("TARGET_SCREEN", "REPARACIONES")
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    context.startActivity(intent)
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.Build,
                contentDescription = "Reparaciones",
                tint = colorResource(R.color.iconos),
                modifier = Modifier
                    .size(35.dp)
            )
        }

        Spacer(modifier = Modifier.size(15.dp))
        // boton tienda
        IconButton(
            onClick = {
                if (onTiendaClick != null) {
                    onTiendaClick()
                } else {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        putExtra("TARGET_SCREEN", "TIENDA")
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    context.startActivity(intent)
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.Storefront,
                contentDescription = "Tienda",
                tint = colorResource(R.color.iconos),
                modifier = Modifier
                    .size(35.dp)
            )
        }

        Spacer(modifier = Modifier.size(15.dp))
        // boton citas
        IconButton(
            onClick = {
                if (onCitasClick != null) {
                    onCitasClick()
                } else {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        putExtra("TARGET_SCREEN", "CITAS")
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    context.startActivity(intent)
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = "Citas",
                tint = colorResource(R.color.iconos),
                modifier = Modifier
                    .size(35.dp)
            )
        }
        Spacer(modifier = Modifier.size(15.dp))
        // boton cuenta
        IconButton(
            onClick = {
                if (onCuentaClick != null) {
                    onCuentaClick()
                } else {
                    val intent = Intent(context, MainActivity::class.java).apply {
                        putExtra("TARGET_SCREEN", "CUENTA")
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    }
                    context.startActivity(intent)
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.AccountBox,
                contentDescription = "Cuenta",
                tint = colorResource(R.color.iconos),
                modifier = Modifier
                    .size(35.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBarraInferior() {
    BarraInferior()
}