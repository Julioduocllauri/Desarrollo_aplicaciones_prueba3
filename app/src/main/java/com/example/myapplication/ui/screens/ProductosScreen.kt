package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.Badge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.viewmodel.ProductoViewModel
import com.example.myapplication.viewmodel.CarritoViewModel
import coil.compose.AsyncImage

@Composable
fun ProductosScreen(viewModel: ProductoViewModel, carritoViewModel: CarritoViewModel? = null, onNavigateToCarrito: (() -> Unit)? = null) {
    val productos = viewModel.listaProductos.collectAsState().value
    val isLoading = viewModel.isLoading.collectAsState().value
    val error = viewModel.error.collectAsState().value
    val cantidadCarrito = carritoViewModel?.listaCarrito?.collectAsState()?.value?.size ?: 0

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                Text("Cargando productos...", modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp))
            }
            error != null -> {
                Column(modifier = Modifier.align(Alignment.Center).padding(16.dp)) {
                    Text("Error: $error", fontSize = 14.sp)
                    Button(onClick = { viewModel.obtenerProductos() }, modifier = Modifier.padding(top = 16.dp)) {
                        Text("Reintentar")
                    }
                }
            }
            productos.isNotEmpty() -> {
                LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    items(productos) { producto ->
                        ProductoCard(producto, carritoViewModel)
                    }
                }
            }
            else -> {
                Text("No hay productos", modifier = Modifier.align(Alignment.Center))
            }
        }
        
        // Badge del carrito arriba a la derecha - Icono de carrito
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Red, shape = CircleShape)
                    .clickable { onNavigateToCarrito?.invoke() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.ShoppingCart,
                    contentDescription = "Carrito",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            
            if (cantidadCarrito > 0) {
                Box(
                    modifier = Modifier
                        .offset(x = 6.dp, y = -6.dp)
                        .size(24.dp)
                        .background(Color(0xFFFF6B35), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = cantidadCarrito.toString(),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun ProductoCard(producto: com.example.myapplication.data.model.Producto, carritoViewModel: CarritoViewModel? = null) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Imagen con mejor manejo de URLs
            val imageUrl = producto.getImagenUrl()

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = producto.nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                    onError = { 
                        println("Error cargando imagen: $imageUrl")
                    },
                    onLoading = {
                        println("Cargando imagen: $imageUrl")
                    }
                )
            }

            // Nombre
            Text(
                text = producto.nombre.takeIf { it.isNotEmpty() } ?: "Sin nombre",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Descripción
            Text(
                text = producto.descripcion.takeIf { it.isNotEmpty() } ?: "Sin descripción",
                fontSize = 12.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )

            // Precio
            Text(
                text = "$${producto.precio.toInt()}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF6B35),
                modifier = Modifier.padding(top = 8.dp)
            )

            // Categoría
            if (!producto.categoria.isNullOrEmpty()) {
                Text(
                    text = "Categoría: ${producto.categoria}",
                    fontSize = 11.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            // Stock
            Text(
                text = "Stock: ${producto.stock}",
                fontSize = 11.sp,
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )

            // Botón
            Button(
                onClick = { 
                    carritoViewModel?.agregarProducto(producto)
                },
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 4.dp)
            ) {
                Text("Agregar", fontSize = 12.sp)
            }
        }
    }
}
