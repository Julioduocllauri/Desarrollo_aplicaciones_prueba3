package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.viewmodel.CarritoViewModel
import com.example.myapplication.viewmodel.UsuarioViewModel
import com.example.myapplication.viewmodel.HistorialCompraViewModel
import com.example.myapplication.data.model.CarritoItem
import coil.compose.AsyncImage

@Composable
fun CarritoScreen(viewModel: CarritoViewModel, usuarioViewModel: UsuarioViewModel, historialViewModel: HistorialCompraViewModel? = null) {
    val items = viewModel.items.collectAsState().value
    val total = viewModel.total.collectAsState().value
    val isLoading = viewModel.isLoading.collectAsState().value
    val error = viewModel.error.collectAsState().value
    val usuario = usuarioViewModel.usuarioActual.collectAsState().value

    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        when {
            isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            error != null -> {
                Text("Error: $error", modifier = Modifier.align(Alignment.Center))
            }
            items.isEmpty() -> {
                Text("Carrito vacío", modifier = Modifier.align(Alignment.Center), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize().padding(bottom = 80.dp)) {
                    item {
                        Text(
                            "Mi Carrito",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF333333)
                        )
                    }
                    items(items) { item ->
                        CarritoItemCard(item, viewModel)
                    }
                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .background(Color(0xFFF5F5F5), shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Text(
                                    "Total: $${total.toInt()}",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFF6B35),
                                    modifier = Modifier.padding(bottom = 16.dp)
                                )
                                if (usuario == null) {
                                    Text("Debes iniciar sesión para comprar.", color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                } else {
                                    Button(
                                        onClick = { 
                                            // Guardar compra en historial
                                            if (usuario != null && items.isNotEmpty()) {
                                                historialViewModel?.agregarCompra(
                                                    usuarioId = usuario.id ?: 0,
                                                    items = items,
                                                    total = total
                                                )
                                            }
                                            viewModel.limpiar()
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp),
                                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF1CB5B5)
                                        )
                                    ) {
                                        Text("Comprar Ahora", color = Color.White, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CarritoItemCard(item: CarritoItem, viewModel: CarritoViewModel) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            
            // Imagen del producto
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color.LightGray, shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                val imageUrl = item.producto.getImagenUrl()
                if (imageUrl.isNotEmpty()) {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = item.producto.nombre,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                    )
                }
            }
            
            // Información del producto
            Column(modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)) {
                Text(
                    item.producto.nombre,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color(0xFF333333)
                )
                Text(
                    "$${item.precioUnitario.toInt()}",
                    fontSize = 12.sp,
                    color = Color(0xFFFF6B35),
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp)
                )
                
                // Controles de cantidad
                Row(
                    modifier = Modifier
                        .padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Qty: ${item.cantidad}",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
            
            // Botón eliminar
            IconButton(
                onClick = { 
                    viewModel.eliminarPorProductoId(item.producto.id)
                },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Eliminar",
                    tint = Color.Red,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}
