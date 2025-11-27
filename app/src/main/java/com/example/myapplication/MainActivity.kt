package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.ProductoViewModel
import com.example.myapplication.viewmodel.UsuarioViewModel
import com.example.myapplication.viewmodel.CarritoViewModel
import com.example.myapplication.ui.screens.ProductosScreen
import com.example.myapplication.ui.screens.RegistroScreen
import com.example.myapplication.ui.screens.CarritoScreen
import com.example.myapplication.ui.screens.HomeScreen
import com.example.myapplication.ui.screens.SplashScreen
import com.example.myapplication.ui.screens.AdminScreen
import com.example.myapplication.viewmodel.AdminViewModel
import com.example.myapplication.viewmodel.HistorialCompraViewModel
import com.example.myapplication.ui.screens.HistorialComprasScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            MyApplicationTheme {
                val productoViewModel: ProductoViewModel = viewModel()
                val usuarioViewModel: UsuarioViewModel = viewModel {
                    UsuarioViewModel(this@MainActivity)
                }
                val carritoViewModel: CarritoViewModel = viewModel()
                val adminViewModel: AdminViewModel = viewModel()
                val historialCompraViewModel: HistorialCompraViewModel = viewModel {
                    HistorialCompraViewModel(this@MainActivity)
                }

                val showSplash = remember { mutableStateOf(true) }
                val selectedTab = remember { mutableStateOf(0) }
                val usuarioActual = usuarioViewModel.usuarioActual.collectAsState().value
                
                if (showSplash.value) {
                    SplashScreen(onSplashComplete = { showSplash.value = false })
                } else {
                    // Si es admin, mostrar panel de admin
                    if (usuarioActual != null && usuarioActual.correo == "admin@gmail.com") {
                        AdminScreen(adminViewModel, usuarioViewModel)
                    } else {
                        // Mostrar interfaz normal
                        val navigationItems = listOf(
                            NavigationItem("Inicio", Icons.Filled.Home),
                            NavigationItem("Productos", Icons.Filled.Store),
                            NavigationItem("Historial", Icons.Filled.ShoppingCart),
                            NavigationItem("Perfil", Icons.Filled.Person),
                            NavigationItem("Carrito", Icons.Filled.ShoppingCart)
                        )

                        Column(modifier = Modifier.fillMaxSize()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .weight(1f)
                            ) {
                                when (selectedTab.value) {
                                    0 -> HomeScreen(onNavigateToProducts = { selectedTab.value = 1 })
                                    1 -> ProductosScreen(productoViewModel, carritoViewModel, onNavigateToCarrito = { 
                                        selectedTab.value = 4
                                    })
                                    2 -> HistorialComprasScreen(historialCompraViewModel, usuarioViewModel)
                                    3 -> RegistroScreen(usuarioViewModel)
                                    4 -> CarritoScreen(carritoViewModel, usuarioViewModel, historialCompraViewModel)
                                }
                            }

                            // Barra de navegación inferior
                            val usuarioLogueado = usuarioViewModel.usuarioActual.collectAsState().value != null
                            NavigationBar(
                                modifier = Modifier.fillMaxWidth(),
                                containerColor = Color(0xFFFFB347)
                            ) {
                                navigationItems.forEachIndexed { index, item ->
                                    NavigationBarItem(
                                        icon = { 
                                            val iconColor = if (index == 3 && usuarioLogueado) {
                                                Color(0xFF1CB5B5)
                                            } else if (selectedTab.value == index) {
                                                Color(0xFF1CB5B5)
                                            } else {
                                                Color(0xFF333333)
                                            }
                                            Icon(item.icon, contentDescription = item.label, tint = iconColor)
                                        },
                                        label = { 
                                            val labelColor = if (index == 3 && usuarioLogueado) {
                                                Color(0xFF1CB5B5)
                                            } else if (selectedTab.value == index) {
                                                Color(0xFF1CB5B5)
                                            } else {
                                                Color(0xFF333333)
                                            }
                                            Text(item.label, color = labelColor)
                                        },
                                        selected = selectedTab.value == index,
                                        onClick = { selectedTab.value = index }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class NavigationItem(val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)