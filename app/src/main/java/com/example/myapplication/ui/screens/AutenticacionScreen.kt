package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.model.Usuario
import com.example.myapplication.viewmodel.UsuarioViewModel
import com.example.myapplication.utils.ValidadorUsuario

@Composable
fun RegistroScreen(viewModel: UsuarioViewModel) {
    val usuarioActual = viewModel.usuarioActual.collectAsState().value
    val isLoading = viewModel.isLoading.collectAsState().value
    val error = viewModel.error.collectAsState().value
    val registroExitoso = viewModel.registroExitoso.collectAsState().value
    val mostrarLogin = remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        if (usuarioActual != null) {
            // Usuario logueado
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "¡Bienvenido!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Usuario: ${usuarioActual.nombre}",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    "Correo: ${usuarioActual.correo}",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
                Button(
                    onClick = { viewModel.logout() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF6B35)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                ) {
                    Text("Cerrar Sesión", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            // Sin usuario logueado
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(32.dp))
                
                Text(
                    "Mi Perfil",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                if (mostrarLogin.value) {
                    LoginContent(viewModel, isLoading, error)
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(
                        onClick = { mostrarLogin.value = false }
                    ) {
                        Text("¿No tienes cuenta? Regístrate", color = Color(0xFF1CB5B5))
                    }
                } else {
                    RegistroContent(viewModel, isLoading, error, registroExitoso)
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(
                        onClick = { mostrarLogin.value = true }
                    ) {
                        Text("¿Ya tienes cuenta? Inicia sesión", color = Color(0xFF1CB5B5))
                    }
                }
            }
        }
    }
}

@Composable
fun LoginContent(viewModel: UsuarioViewModel, isLoading: Boolean, error: String?) {
    val correo = remember { mutableStateOf("") }
    val contrasena = remember { mutableStateOf("") }
    val erroresValidacion = remember { mutableStateOf(emptyMap<String, String?>()) }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = correo.value,
            onValueChange = { 
                correo.value = it
                erroresValidacion.value = ValidadorUsuario.validarLogin(correo.value, contrasena.value)
            },
            label = { Text("Correo") },
            isError = erroresValidacion.value["correo"] != null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp)
        )
        if (erroresValidacion.value["correo"] != null) {
            Text(
                erroresValidacion.value["correo"]!!,
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier.padding(bottom = 12.dp, start = 8.dp)
            )
        } else {
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        OutlinedTextField(
            value = contrasena.value,
            onValueChange = { 
                contrasena.value = it
                erroresValidacion.value = ValidadorUsuario.validarLogin(correo.value, contrasena.value)
            },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            isError = erroresValidacion.value["contrasena"] != null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp)
        )
        if (erroresValidacion.value["contrasena"] != null) {
            Text(
                erroresValidacion.value["contrasena"]!!,
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier.padding(bottom = 12.dp, start = 8.dp)
            )
        } else {
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        if (error != null) {
            Text(
                "Error: $error",
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        Button(
            onClick = {
                val errores = ValidadorUsuario.validarLogin(correo.value, contrasena.value)
                if (errores.values.all { it == null }) {
                    viewModel.login(correo.value, contrasena.value)
                } else {
                    erroresValidacion.value = errores
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1CB5B5)
            ),
            enabled = !isLoading && erroresValidacion.value.values.all { it == null }
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.height(20.dp))
            } else {
                Text("Iniciar Sesión", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun RegistroContent(viewModel: UsuarioViewModel, isLoading: Boolean, error: String?, registroExitoso: Boolean) {
    val nombre = remember { mutableStateOf("") }
    val correo = remember { mutableStateOf("") }
    val contrasena = remember { mutableStateOf("") }
    val erroresValidacion = remember { mutableStateOf(emptyMap<String, String?>()) }

    if (registroExitoso) {
        Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "¡Registro exitoso!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Green
                )
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = nombre.value,
                onValueChange = { 
                    nombre.value = it
                    erroresValidacion.value = ValidadorUsuario.validarRegistro(nombre.value, correo.value, contrasena.value)
                },
                label = { Text("Nombre") },
                isError = erroresValidacion.value["nombre"] != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)
            )
            if (erroresValidacion.value["nombre"] != null) {
                Text(
                    erroresValidacion.value["nombre"]!!,
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 12.dp, start = 8.dp)
                )
            } else {
                Spacer(modifier = Modifier.height(12.dp))
            }

            OutlinedTextField(
                value = correo.value,
                onValueChange = { 
                    correo.value = it
                    erroresValidacion.value = ValidadorUsuario.validarRegistro(nombre.value, correo.value, contrasena.value)
                },
                label = { Text("Correo") },
                isError = erroresValidacion.value["correo"] != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)
            )
            if (erroresValidacion.value["correo"] != null) {
                Text(
                    erroresValidacion.value["correo"]!!,
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 12.dp, start = 8.dp)
                )
            } else {
                Spacer(modifier = Modifier.height(12.dp))
            }

            OutlinedTextField(
                value = contrasena.value,
                onValueChange = { 
                    contrasena.value = it
                    erroresValidacion.value = ValidadorUsuario.validarRegistro(nombre.value, correo.value, contrasena.value)
                },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                isError = erroresValidacion.value["contrasena"] != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)
            )
            if (erroresValidacion.value["contrasena"] != null) {
                Text(
                    erroresValidacion.value["contrasena"]!!,
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 12.dp, start = 8.dp)
                )
            } else {
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (error != null) {
                Text(
                    "Error: $error",
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            Button(
                onClick = {
                    val errores = ValidadorUsuario.validarRegistro(nombre.value, correo.value, contrasena.value)
                    if (errores.values.all { it == null }) {
                        val usuario = Usuario(
                            nombre = nombre.value,
                            correo = correo.value,
                            password = contrasena.value,
                            activo = true,
                            fechaRegistro = java.sql.Date(System.currentTimeMillis())
                        )
                        viewModel.registrar(usuario)
                    } else {
                        erroresValidacion.value = errores
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1CB5B5)
                ),
                enabled = !isLoading && erroresValidacion.value.values.all { it == null }
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.height(20.dp))
                } else {
                    Text("Registrarse", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun LoginScreen(viewModel: UsuarioViewModel) {
    val correo = remember { mutableStateOf("") }
    val contrasena = remember { mutableStateOf("") }
    val isLoading = viewModel.isLoading.collectAsState().value
    val error = viewModel.error.collectAsState().value

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = correo.value,
                onValueChange = { correo.value = it },
                label = { Text("Correo") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = contrasena.value,
                onValueChange = { contrasena.value = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )
            if (error != null) {
                Text("Error: $error", modifier = Modifier.padding(bottom = 8.dp))
            }
            Button(
                onClick = { /* TODO: Implementar login */ },
                modifier = Modifier.align(Alignment.CenterHorizontally),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text("Iniciar Sesión")
                }
            }
        }
    }
}
