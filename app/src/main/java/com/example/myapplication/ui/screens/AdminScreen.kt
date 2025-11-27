package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.myapplication.data.model.Producto
import com.example.myapplication.viewmodel.AdminViewModel

@Composable
fun AdminScreen(viewModel: AdminViewModel, onLogout: () -> Unit) {
    var tabSeleccionada by remember { mutableStateOf(0) }
    val productos = viewModel.listaProductos.collectAsState().value
    val isLoading = viewModel.isLoading.collectAsState().value
    val error = viewModel.error.collectAsState().value
    val successMessage = viewModel.successMessage.collectAsState().value

    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF3F51B5)),
            color = Color(0xFF3F51B5)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Panel de Administración",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Button(onClick = onLogout, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
                    Text("Cerrar Sesión")
                }
            }
        }

        // Mensajes de éxito/error
        if (error != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFCDD2)),
                color = Color(0xFFFFCDD2)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(error, fontSize = 12.sp, color = Color.Red, modifier = Modifier.weight(1f))
                    Button(onClick = { viewModel.limpiarMensajes() }, modifier = Modifier.size(80.dp, 30.dp)) {
                        Text("X", fontSize = 10.sp)
                    }
                }
            }
        }

        if (successMessage != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFC8E6C9)),
                color = Color(0xFFC8E6C9)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(successMessage, fontSize = 12.sp, color = Color.Green, modifier = Modifier.weight(1f))
                    Button(onClick = { viewModel.limpiarMensajes() }, modifier = Modifier.size(80.dp, 30.dp)) {
                        Text("X", fontSize = 10.sp)
                    }
                }
            }
        }

        // Tabs
        TabRow(selectedTabIndex = tabSeleccionada) {
            Tab(
                selected = tabSeleccionada == 0,
                onClick = { tabSeleccionada = 0 },
                text = { Text("Gestionar Stock") }
            )
            Tab(
                selected = tabSeleccionada == 1,
                onClick = { tabSeleccionada = 1 },
                text = { Text("Agregar Producto") }
            )
        }

        // Contenido
        when (tabSeleccionada) {
            0 -> GestionarStockTab(productos, viewModel, isLoading)
            1 -> AgregarProductoTab(viewModel, isLoading)
        }
    }
}

@Composable
fun GestionarStockTab(productos: List<Producto>, viewModel: AdminViewModel, isLoading: Boolean) {
    // Recargar productos cuando entres a esta tab
    LaunchedEffect(Unit) {
        viewModel.obtenerProductos()
    }
    
    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        items(productos) { producto ->
            ProductoAdminCard(producto, viewModel)
        }
    }
}

@Composable
fun ProductoAdminCard(producto: Producto, viewModel: AdminViewModel) {
    var mostrarDialogoStock by remember { mutableStateOf(false) }
    var mostrarDialogoEliminar by remember { mutableStateOf(false) }
    var nuevoStock by remember { mutableStateOf(producto.getStockDisplay().toString()) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = producto.nombre,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Precio: $${producto.precio.toInt()}",
                fontSize = 12.sp,
                color = Color.Gray
            )
            Text(
                text = "Stock Actual: ${producto.getStockDisplay()}",
                fontSize = 12.sp,
                color = Color.Blue
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { mostrarDialogoStock = true },
                    modifier = Modifier.weight(1f).padding(end = 4.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4DB6AC))
                ) {
                    Icon(Icons.Filled.Edit, "Editar Stock", modifier = Modifier.size(16.dp))
                    Text("Stock", fontSize = 10.sp)
                }
                Button(
                    onClick = { mostrarDialogoEliminar = true },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Icon(Icons.Filled.Delete, "Eliminar", modifier = Modifier.size(16.dp))
                    Text("Eliminar", fontSize = 10.sp)
                }
            }
        }
    }

    // Diálogo de editar stock
    if (mostrarDialogoStock) {
        Dialog(onDismissRequest = { mostrarDialogoStock = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Actualizar Stock", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    TextField(
                        value = nuevoStock,
                        onValueChange = { nuevoStock = it },
                        label = { Text("Nuevo Stock") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                            keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Button(onClick = { mostrarDialogoStock = false }) {
                            Text("Cancelar")
                        }
                        Button(
                            onClick = {
                                val stock = nuevoStock.toIntOrNull() ?: 0
                                viewModel.actualizarStock(producto.id, stock)
                                mostrarDialogoStock = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4DB6AC))
                        ) {
                            Text("Guardar")
                        }
                    }
                }
            }
        }
    }

    // Diálogo de confirmar eliminación
    if (mostrarDialogoEliminar) {
        Dialog(onDismissRequest = { mostrarDialogoEliminar = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("¿Eliminar Producto?", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(
                        "¿Estás seguro de que deseas eliminar '${producto.nombre}'?",
                        fontSize = 12.sp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Button(onClick = { mostrarDialogoEliminar = false }) {
                            Text("Cancelar")
                        }
                        Button(
                            onClick = {
                                viewModel.eliminarProducto(producto.id)
                                mostrarDialogoEliminar = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AgregarProductoTab(viewModel: AdminViewModel, isLoading: Boolean) {
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var urlImagen by remember { mutableStateOf("") }
    var linkMercado by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Agregar Nuevo Producto",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del Producto") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        TextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            )
        )

        TextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        TextField(
            value = urlImagen,
            onValueChange = { urlImagen = it },
            label = { Text("URL Imagen") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        TextField(
            value = linkMercado,
            onValueChange = { linkMercado = it },
            label = { Text("Link Mercado Libre") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        TextField(
            value = stock,
            onValueChange = { stock = it },
            label = { Text("Stock") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            )
        )

        Button(
            onClick = {
                if (nombre.isNotEmpty() && precio.isNotEmpty() && urlImagen.isNotEmpty()) {
                    val nuevoProducto = Producto(
                        nombre = nombre,
                        precio = precio.toDoubleOrNull() ?: 0.0,
                        descripcion = descripcion,
                        urlImagen = urlImagen,
                        url = urlImagen,  // Usar la URL de imagen como URL del producto
                        stock = stock.toIntOrNull() ?: 0,
                        activo = true,
                        destacado = false
                    )
                    viewModel.agregarProducto(nuevoProducto)
                    // Limpiar campos
                    nombre = ""
                    precio = ""
                    descripcion = ""
                    urlImagen = ""
                    linkMercado = ""
                    stock = ""
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4DB6AC))
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    strokeWidth = 2.dp,
                    color = Color.White
                )
            } else {
                Text("Agregar Producto")
            }
        }
    }
}
