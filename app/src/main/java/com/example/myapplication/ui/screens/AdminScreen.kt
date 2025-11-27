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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.model.Producto
import com.example.myapplication.viewmodel.AdminViewModel
import com.example.myapplication.viewmodel.UsuarioViewModel

@Composable
fun AdminScreen(viewModel: AdminViewModel, usuarioViewModel: UsuarioViewModel? = null) {
    val selectedTab = remember { mutableStateOf(0) }
    
    Column(modifier = Modifier.fillMaxSize()) {
        // Header con botón logout
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1CB5B5))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Panel de Administración",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = { usuarioViewModel?.logout() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B35))
            ) {
                Text("Logout", color = Color.White, fontSize = 12.sp)
            }
        }
        
        TabRow(selectedTabIndex = selectedTab.value) {
            Tab(
                selected = selectedTab.value == 0,
                onClick = { selectedTab.value = 0 },
                text = { Text("Gestionar Stock") }
            )
            Tab(
                selected = selectedTab.value == 1,
                onClick = { selectedTab.value = 1 },
                text = { Text("Agregar Producto") }
            )
            Tab(
                selected = selectedTab.value == 2,
                onClick = { selectedTab.value = 2 },
                text = { Text("Usuarios") }
            )
        }
        
        when (selectedTab.value) {
            0 -> GestionarStockTab(viewModel)
            1 -> AgregarProductoTab(viewModel, usuarioViewModel)
            2 -> GestionarUsuariosTab(usuarioViewModel)
        }
    }
}

@Composable
fun GestionarStockTab(viewModel: AdminViewModel) {
    val productos = viewModel.productos.collectAsState().value
    val isLoading = viewModel.isLoading.collectAsState().value
    val error = viewModel.error.collectAsState().value
    val editingProductoId = remember { mutableStateOf<Int?>(null) }
    val nuevoStock = remember { mutableStateOf("") }
    
    Box(modifier = Modifier.fillMaxSize()) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (error != null) {
            Text("Error: $error", modifier = Modifier.align(Alignment.Center), color = Color.Red)
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                items(productos) { producto ->
                    ProductoStockCard(
                        producto = producto,
                        onEditClick = {
                            editingProductoId.value = producto.id
                            nuevoStock.value = producto.stock.toString()
                        },
                        onDeleteClick = { viewModel.eliminarProducto(producto.id) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
    
    // Dialog para editar stock
    if (editingProductoId.value != null) {
        EditStockDialog(
            productoId = editingProductoId.value!!,
            nuevoStock = nuevoStock.value,
            onStockChange = { nuevoStock.value = it },
            onConfirm = {
                val stock = nuevoStock.value.toIntOrNull()
                if (stock != null) {
                    viewModel.actualizarStock(editingProductoId.value!!, stock)
                    editingProductoId.value = null
                }
            },
            onDismiss = { editingProductoId.value = null }
        )
    }
}

@Composable
fun AgregarProductoTab(viewModel: AdminViewModel, usuarioViewModel: UsuarioViewModel? = null) {
    val nombre = remember { mutableStateOf("") }
    val descripcion = remember { mutableStateOf("") }
    val urlImagen = remember { mutableStateOf("") }
    val urlMercado = remember { mutableStateOf("") }
    val precio = remember { mutableStateOf("") }
    val stock = remember { mutableStateOf("") }
    val categoria = remember { mutableStateOf("") }
    val isLoading = viewModel.isLoading.collectAsState().value
    val error = viewModel.error.collectAsState().value
    val localError = remember { mutableStateOf<String?>(null) }
    val usuario = usuarioViewModel?.usuarioActual?.collectAsState()?.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Agregar Nuevo Producto", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre.value,
            onValueChange = { nombre.value = it },
            label = { Text("Nombre del Producto") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = descripcion.value,
            onValueChange = { descripcion.value = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = urlImagen.value,
            onValueChange = { urlImagen.value = it },
            label = { Text("URL de Imagen") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = urlMercado.value,
            onValueChange = { urlMercado.value = it },
            label = { Text("Link Mercado") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = categoria.value,
            onValueChange = { categoria.value = it },
            label = { Text("Categoría") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = precio.value,
            onValueChange = { precio.value = it },
            label = { Text("Precio") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = stock.value,
            onValueChange = { stock.value = it },
            label = { Text("Stock") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (error != null) {
            Text("Error: $error", color = Color.Red, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
        }
        if (localError.value != null) {
            Text("Error: ${localError.value}", color = Color.Red, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {
                localError.value = null
                if (usuario == null) {
                    localError.value = "Debes iniciar sesión para agregar productos."
                    return@Button
                }
                val nombreVal = nombre.value.trim()
                val precioVal = precio.value.toDoubleOrNull()
                val stockVal = stock.value.toIntOrNull()
                if (nombreVal.isEmpty()) {
                    localError.value = "El nombre es obligatorio."
                    return@Button
                }
                if (precioVal == null || precioVal <= 0.0) {
                    localError.value = "El precio debe ser un número positivo."
                    return@Button
                }
                if (stockVal == null || stockVal < 0) {
                    localError.value = "El stock debe ser un número entero mayor o igual a 0."
                    return@Button
                }
                viewModel.agregarProducto(
                    nombre = nombreVal,
                    descripcion = descripcion.value.trim(),
                    urlImagen = urlImagen.value.trim().ifEmpty { null },
                    urlMercado = urlMercado.value.trim().ifEmpty { null },
                    precio = precioVal,
                    categoria = categoria.value.trim().ifEmpty { null },
                    stock = stockVal
                )
                // Limpiar campos
                nombre.value = ""
                descripcion.value = ""
                urlImagen.value = ""
                urlMercado.value = ""
                precio.value = ""
                categoria.value = ""
                stock.value = ""
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1CB5B5)),
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.height(20.dp))
            } else {
                Text("Agregar Producto", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ProductoStockCard(
    producto: Producto,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(producto.nombre, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("Stock actual: ${producto.stock}", fontSize = 14.sp, color = Color.Gray)
            Row(modifier = Modifier.padding(top = 8.dp)) {
                IconButton(onClick = onEditClick) {
                    Icon(Icons.Filled.Edit, contentDescription = "Editar", tint = Color(0xFF1CB5B5))
                }
                IconButton(onClick = onDeleteClick) {
                    Icon(Icons.Filled.Delete, contentDescription = "Eliminar", tint = Color.Red)
                }
            }
        }
    }
}

@Composable
fun EditStockDialog(
    productoId: Int,
    nuevoStock: String,
    onStockChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Actualizar Stock", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = nuevoStock,
                    onValueChange = onStockChange,
                    label = { Text("Nuevo Stock") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                    ) {
                        Text("Cancelar", color = Color.White)
                    }
                    Button(
                        onClick = onConfirm,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1CB5B5))
                    ) {
                        Text("Confirmar", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun GestionarUsuariosTab(usuarioViewModel: UsuarioViewModel? = null) {
    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if (usuarioViewModel == null) {
            Text("Error: UsuarioViewModel no disponible", modifier = Modifier.align(Alignment.Center), color = Color.Red)
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                Text("Gestión de Usuarios", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Aquí se pueden administrar los usuarios registrados en el sistema.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Opciones disponibles:", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("• Ver lista de usuarios")
                        Text("• Editar información de usuarios")
                        Text("• Desactivar o eliminar usuarios")
                        Text("• Ver historial de compras de usuarios")
                    }
                }
            }
        }
    }
}
