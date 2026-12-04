package com.appmov.compupapus

import android.os.Bundle
import com.appmov.compupapus.ui.theme.AddCardScreen
import com.appmov.compupapus.ui.theme.CheckoutScreen
import com.appmov.compupapus.ui.theme.Cyan
import com.appmov.compupapus.ui.theme.HomeScreen
import com.appmov.compupapus.ui.theme.Muted
import com.appmov.compupapus.ui.theme.Navy
import com.appmov.compupapus.ui.theme.Panel
import com.appmov.compupapus.ui.theme.Panel2
import com.appmov.compupapus.ui.theme.PaymentScreen
import com.appmov.compupapus.ui.theme.RegisterScreen
import com.appmov.compupapus.ui.theme.Blue
import com.appmov.compupapus.ui.theme.White
import com.appmov.compupapus.ui.theme.SnackbarMessage
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.Triple

private enum class AppScreen { Home, Register, Checkout, Payment, AddCard }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 12, 22)
        window.navigationBarColor = android.graphics.Color.rgb(8, 12, 22)
        setContent { JaredApp() }
    }
}

@Composable
fun JaredApp() {
    var screen by remember { mutableStateOf(AppScreen.Home) }
    var selectedMethod by remember { mutableStateOf("Tarjeta de crédito") }
    var selectedPickup by remember { mutableStateOf("Envío a domicilio") }
    var savedCard by remember { mutableStateOf("Visa •••• 4242") }
    var message by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Cyan, onPrimary = White, background = Navy, surface = Panel,
        onSurface = White, secondary = Blue
    )) {
        Scaffold(
            containerColor = Navy,
            topBar = {
                JaredTopBar(
                    title = when (screen) {
                        AppScreen.Home -> "Jared"
                        AppScreen.Register -> "Registro"
                        AppScreen.Checkout -> "Finaliza tu compra"
                        AppScreen.Payment -> "Método de pago"
                        AppScreen.AddCard -> "Añadir tarjeta"
                    },
                    canGoBack = screen == AppScreen.Payment || screen == AppScreen.AddCard,
                    onBack = { screen = if (screen == AppScreen.AddCard) AppScreen.Payment else AppScreen.Checkout },
                    onCart = { screen = AppScreen.Checkout }
                )
            },
            bottomBar = { BottomNavigationBar(screen) { screen = it } }
        ) { insets ->
            Box(Modifier.fillMaxSize().padding(insets)) {
                when (screen) {
                    AppScreen.Home -> HomeScreen(
                        onBook = { screen = AppScreen.Register },
                        onShop = { screen = AppScreen.Checkout }
                    )
                    AppScreen.Register -> RegisterScreen(
                        message = message,
                        onRegister = { message = "Listo, tu registro quedó preparado." }
                    )
                    AppScreen.Checkout -> CheckoutScreen(
                        selectedMethod = selectedMethod,
                        onMethod = { selectedMethod = it },
                        selectedPickup = selectedPickup,
                        onPickup = { selectedPickup = it },
                        onAddCard = { screen = AppScreen.AddCard },
                        onContinue = { screen = AppScreen.Payment }
                    )
                    AppScreen.Payment -> PaymentScreen(
                        method = selectedMethod,
                        card = savedCard,
                        onMethod = { selectedMethod = it },
                        onAddCard = { screen = AppScreen.AddCard },
                        onFinish = { message = "Pago de demostración listo. Conecta una pasarela para cobrar." }
                    )
                    AppScreen.AddCard -> AddCardScreen(
                        onSave = { name, lastFour ->
                            savedCard = "Visa •••• $lastFour"
                            selectedMethod = "Tarjeta de crédito"
                            message = "Tarjeta de $name guardada en esta demostración."
                            screen = AppScreen.Payment
                        }
                    )
                }
                if (message.isNotBlank() && screen != AppScreen.Register) {
                    SnackbarMessage(message, Modifier.align(Alignment.BottomCenter))
                }
            }
        }
    }
}

@Composable
private fun JaredTopBar(title: String, canGoBack: Boolean, onBack: () -> Unit, onCart: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().height(58.dp).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(onClick = if (canGoBack) onBack else { {} }) {
            Icon(
                if (canGoBack) Icons.Default.ArrowBack else Icons.Default.Menu,
                contentDescription = "Menú", tint = White
            )
        }
        Text(
            title,
            color = if (title == "Jared") Cyan else White,
            fontSize = 17.sp, fontWeight = FontWeight.Bold
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, contentDescription = "Buscar", tint = White, modifier = Modifier.size(21.dp))
            Spacer(Modifier.width(13.dp))
            IconButton(onClick = onCart, modifier = Modifier.size(38.dp)) {
                Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito", tint = Cyan)
            }
        }
    }
}

@Composable
private fun BottomNavigationBar(screen: AppScreen, onNavigate: (AppScreen) -> Unit) {
    NavigationBar(containerColor = Navy, contentColor = White, tonalElevation = 0.dp) {
        val items = listOf(
            Triple("Inicio", Icons.Default.Home, AppScreen.Home),
            Triple("Servicios", Icons.Default.Build, AppScreen.Home),
            Triple("Citas", Icons.Default.CalendarMonth, AppScreen.Register),
            Triple("Carrito", Icons.Default.ShoppingCart, AppScreen.Checkout),
            Triple("Cuenta", Icons.Default.AccountCircle, AppScreen.Register)
        )
        items.forEach { (label, icon, destination) ->
            NavigationBarItem(
                selected = when (label) {
                    "Inicio" -> screen == AppScreen.Home
                    "Carrito" -> screen == AppScreen.Checkout || screen == AppScreen.Payment || screen == AppScreen.AddCard
                    "Cuenta" -> screen == AppScreen.Register
                    else -> false
                },
                onClick = { onNavigate(destination) },
                icon = { Icon(icon, contentDescription = label, modifier = Modifier.size(21.dp)) },
                label = { Text(label, fontSize = 9.sp, maxLines = 1) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Cyan, selectedTextColor = Cyan,
                    unselectedIconColor = Muted, unselectedTextColor = Muted,
                    indicatorColor = Panel2
                )
            )
        }
    }
}
