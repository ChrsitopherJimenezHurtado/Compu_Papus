package com.appmov.compupapus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.appmov.compupapus.data.Producto
import com.appmov.compupapus.data.User
import com.appmov.compupapus.data.UserRepository
import com.appmov.compupapus.ui.theme.AgendarCitaScreen
import com.appmov.compupapus.ui.theme.componentes.BarraInferior
import com.appmov.compupapus.ui.theme.componentes.BarraSuperior
import kotlinx.coroutines.delay

enum class AppScreen {
    Carga,
    Home,
    Register,
    Checkout,
    Payment,
    AddCard,
    Menu,
    Carrito,
    Citas,
    SeguirEnvio,
    AgendarCitas,
    Perfil,
    Reparaciones,
    ComponentesYPartes,
    MostrarProducto,
    InicioSesion
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 12, 22)
        window.navigationBarColor = android.graphics.Color.rgb(8, 12, 22)
        val target = intent?.getStringExtra("TARGET_SCREEN")
        val searchQueryExtra = intent?.getStringExtra("SEARCH_QUERY") ?: ""
        val initialScreen = when {
            searchQueryExtra.isNotBlank() -> AppScreen.ComponentesYPartes
            target == "MENU" -> AppScreen.Menu
            target == "REPARACIONES" -> AppScreen.Reparaciones
            target == "TIENDA" -> AppScreen.ComponentesYPartes
            target == "CITAS" -> AppScreen.Citas
            target == "CUENTA" -> AppScreen.Perfil
            target == "CARRITO" -> AppScreen.Carrito
            else -> AppScreen.Carga
        }
        setContent { JaredApp(initialScreen = initialScreen, initialQuery = searchQueryExtra) }
    }
}

@Composable
fun JaredApp(initialScreen: AppScreen = AppScreen.Carga, initialQuery: String = "") {
    var screen by remember { mutableStateOf(initialScreen) }
    var searchQuery by remember { mutableStateOf(initialQuery) }
    var currentUser by remember { mutableStateOf<User?>(null) }
    var isLoggedIn by remember { mutableStateOf(false) }

    val activeSession = UserRepository.getSession(currentUser)
    val cartItems = activeSession.cartItems
    val citasItems = activeSession.citasItems
    val reparacionesItems = activeSession.reparacionesItems

    var selectedMethod by remember { mutableStateOf(activeSession.selectedMethod) }
    var selectedPickup by remember { mutableStateOf("Recolección a domicilio") }
    var selectedDeviceType by remember { mutableStateOf("Laptop") }
    var isCartCheckout by remember { mutableStateOf(false) }
    var savedCard by remember { mutableStateOf(activeSession.savedCard) }
    var message by remember { mutableStateOf("") }
    var selectedProducto by remember { mutableStateOf<Producto?>(null) }
    var isFromProfile by remember { mutableStateOf(false) }

    LaunchedEffect(message) {
        if (message.isNotBlank()) {
            delay(3000)
            message = ""
        }
    }

    fun addToCart(producto: Producto, cantidad: Int = 1) {
        val parsedPrice = producto.precio.replace(",", "").toDoubleOrNull() ?: 0.0
        val existingIndex = cartItems.indexOfFirst { it.title == producto.nombre }
        if (existingIndex >= 0) {
            val existing = cartItems[existingIndex]
            cartItems[existingIndex] = existing.copy(quantity = existing.quantity + cantidad)
        } else {
            cartItems.add(
                CartItemData(
                    title = producto.nombre,
                    subtitle = "Componente de computación",
                    price = parsedPrice,
                    quantity = cantidad,
                    imageName = producto.imagen
                )
            )
        }
        message = "¡Producto añadido al carrito!"
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Cyan, onPrimary = White, background = Navy, surface = Panel,
        onSurface = White, secondary = Blue
    )) {
        val hideBars = screen == AppScreen.Menu || screen == AppScreen.Carga || screen == AppScreen.InicioSesion || screen == AppScreen.Register
        Scaffold(
            containerColor = Navy,
            topBar = {
                if (!hideBars) {
                    BarraSuperior(
                        showSearch = (screen == AppScreen.Home || screen == AppScreen.ComponentesYPartes),
                        onMenuClick = { screen = AppScreen.Menu },
                        onCartClick = { screen = AppScreen.Carrito },
                        onSearch = { query ->
                            searchQuery = query
                            screen = AppScreen.ComponentesYPartes
                        }
                    )
                }
            },
            bottomBar = {
                if (!hideBars) {
                    BarraInferior(
                        onHomeClick = { screen = AppScreen.Home },
                        onReparacionesClick = { screen = AppScreen.Reparaciones },
                        onTiendaClick = {
                            searchQuery = ""
                            screen = AppScreen.ComponentesYPartes
                        },
                        onCitasClick = { screen = AppScreen.Citas },
                        onCuentaClick = {
                            screen = AppScreen.Perfil
                        }
                    )
                }
            }
        ) { insets ->
            Box(Modifier.fillMaxSize().padding(insets)) {
                AnimatedContent(
                    targetState = screen,
                    transitionSpec = {
                        (fadeIn(animationSpec = tween(280)) + slideInHorizontally(animationSpec = tween(280), initialOffsetX = { fullWidth -> fullWidth / 4 })) togetherWith
                        (fadeOut(animationSpec = tween(280)) + slideOutHorizontally(animationSpec = tween(280), targetOffsetX = { fullWidth -> -fullWidth / 4 }))
                    },
                    label = "ScreenTransition"
                ) { targetScreen ->
                    when (targetScreen) {
                        AppScreen.Carga -> PantallaDeCargaScreen(
                            onLoadingFinished = {
                                screen = AppScreen.InicioSesion
                            }
                        )
                        AppScreen.Home -> HomeScreen(
                            onBook = { screen = AppScreen.AgendarCitas },
                            onShop = { deviceName ->
                                isCartCheckout = false
                                selectedDeviceType = deviceName
                                screen = AppScreen.Checkout
                            }
                        )
                        AppScreen.Register -> RegisterScreen(
                            message = message,
                            onRegister = { user ->
                                currentUser = user
                                isLoggedIn = true
                                message = "¡Registro exitoso! Sesión iniciada."
                                screen = AppScreen.Home
                            },
                            onSocialLogin = { provider ->
                                currentUser = User(provider, "Usuario", "", "usuario@$provider.com", "", "")
                                isLoggedIn = true
                                message = "¡Sesión iniciada con $provider!"
                                screen = AppScreen.Home
                            }
                        )
                        AppScreen.Checkout -> CheckoutScreen(
                            selectedMethod = selectedMethod,
                            onMethod = { selectedMethod = it; activeSession.selectedMethod = it },
                            selectedPickup = selectedPickup,
                            onPickup = { selectedPickup = it },
                            onAddCard = { screen = AppScreen.AddCard },
                            onContinue = {
                                isFromProfile = false
                                screen = AppScreen.Payment
                            },
                            items = if (isCartCheckout) cartItems else emptyList(),
                            selectedDevice = selectedDeviceType,
                            isCartCheckout = isCartCheckout
                        )
                        AppScreen.Payment -> PaymentScreen(
                            method = selectedMethod,
                            card = savedCard,
                            onMethod = { selectedMethod = it; activeSession.selectedMethod = it },
                            onAddCard = { screen = AppScreen.AddCard },
                            onFinish = { message = "Pago de demostración listo. Conecta una pasarela para cobrar." },
                            showSummaryAndPayButton = !isFromProfile,
                            subtotal = if (isCartCheckout) cartItems.sumOf { it.price * it.quantity } else when (selectedDeviceType) {
                                "Computadora" -> 599.00
                                "Tablet" -> 399.00
                                "Celular" -> 349.00
                                "Accesorios", "Protección" -> 299.00
                                else -> 499.00
                            },
                            shippingCost = if (selectedPickup.contains("domicilio", ignoreCase = true) || selectedPickup.contains("recolección", ignoreCase = true)) 249.00 else 0.0
                        )
                        AppScreen.AddCard -> AddCardScreen(
                            onSave = { name, lastFour ->
                                savedCard = "Visa •••• $lastFour"
                                activeSession.savedCard = savedCard
                                selectedMethod = "Tarjeta de crédito"
                                activeSession.selectedMethod = selectedMethod
                                message = "Tarjeta de $name guardada en esta demostración."
                                screen = AppScreen.Payment
                            }
                        )
                        AppScreen.Menu -> MenuHamburguesaScreen(
                            onNavigate = { route ->
                                screen = when (route) {
                                    "home" -> AppScreen.Home
                                    "catalogo" -> {
                                        searchQuery = ""
                                        AppScreen.ComponentesYPartes
                                    }
                                    "mantenimiento" -> AppScreen.SeguirEnvio
                                    "citas" -> AppScreen.Citas
                                    "equipos" -> AppScreen.Reparaciones
                                    "cotizaciones" -> AppScreen.Checkout
                                    "perfil" -> AppScreen.Perfil
                                    else -> screen
                                }
                            }
                        )
                        AppScreen.Carrito -> CarritoScreen(
                            items = cartItems,
                            metodoEntrega = selectedPickup,
                            onMetodoEntregaChange = { selectedPickup = it },
                            onBack = { screen = AppScreen.Home },
                            onContinue = {
                                isCartCheckout = true
                                isFromProfile = false
                                screen = AppScreen.Payment
                            }
                        )
                        AppScreen.Citas -> CitasScreen(
                            citas = citasItems,
                            onAgendarClick = { screen = AppScreen.AgendarCitas }
                        )
                        AppScreen.SeguirEnvio -> SeguirEnvioScreen()
                        AppScreen.AgendarCitas -> AgendarCitaScreen(
                            onCitaAgregada = { nuevaCita ->
                                citasItems.add(nuevaCita)
                                message = "¡Cita agendada con éxito!"
                                screen = AppScreen.Citas
                            }
                        )
                        AppScreen.Perfil -> PerfilScreen(
                            nombreUsuario = currentUser?.let { "${it.nombre} ${it.apellidoPaterno}".trim() } ?: "Invitado",
                            correoUsuario = currentUser?.correo ?: "invitado@compupapus.com",
                            onNavigateCitas = { screen = AppScreen.Citas },
                            onNavigatePedidos = { screen = AppScreen.SeguirEnvio },
                            onNavigateReparaciones = { screen = AppScreen.Reparaciones },
                            onNavigatePagos = {
                                isFromProfile = true
                                screen = AppScreen.Payment
                            },
                            onLogoutClick = {
                                currentUser = null
                                isLoggedIn = false
                                message = "Sesión cerrada correctamente."
                                screen = AppScreen.InicioSesion
                            }
                        )
                        AppScreen.Reparaciones -> ReparacionessScreen(
                            reparaciones = reparacionesItems
                        )
                        AppScreen.ComponentesYPartes -> ComponentesYPartesScreen(
                            searchQuery = searchQuery,
                            onProductClick = { prod ->
                                selectedProducto = prod
                                screen = AppScreen.MostrarProducto
                            },
                            onAddToCart = { prod -> addToCart(prod) }
                        )
                        AppScreen.MostrarProducto -> MostrarProductoScreen(
                            producto = selectedProducto,
                            onBack = { screen = AppScreen.ComponentesYPartes },
                            onAddToCart = { prod, qty -> addToCart(prod, qty) }
                        )
                        AppScreen.InicioSesion -> InicioSesionScreen(
                            onLoginSuccess = { user ->
                                currentUser = user
                                isLoggedIn = true
                                message = "¡Bienvenido de nuevo!"
                                screen = AppScreen.Home
                            },
                            onSocialLogin = { provider ->
                                currentUser = User(provider, "Usuario", "", "usuario@$provider.com", "", "")
                                isLoggedIn = true
                                message = "¡Sesión iniciada con $provider!"
                                screen = AppScreen.Home
                            },
                            onRegisterClick = {
                                screen = AppScreen.Register
                            }
                        )
                    }
                }
                if (message.isNotBlank() && screen != AppScreen.Register) {
                    SnackbarMessage(message, Modifier.align(Alignment.BottomCenter))
                }
            }
        }
    }
}
