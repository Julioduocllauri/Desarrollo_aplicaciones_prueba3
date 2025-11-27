package com.example.myapplication.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import com.example.myapplication.R

@Composable
fun HomeScreen(onNavigateToProducts: () -> Unit) {
    val offsetX = remember { Animatable(0f) }
    
    LaunchedEffect(Unit) {
        offsetX.animateTo(
            targetValue = -2000f,
            animationSpec = infiniteRepeatable(
                animation = tween(20000, easing = LinearEasing),
                repeatMode = androidx.compose.animation.core.RepeatMode.Restart
            )
        )
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Espaciador superior
            Box(modifier = Modifier.padding(top = 16.dp))

            // Logo principal
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(28.dp)
                    )
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier.size(160.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Text(
                text = "¡Bienvenido!",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 24.dp),
                color = Color(0xFF333333)
            )

            Text(
                text = "A nuestra tienda online",
                fontSize = 20.sp,
                color = Color(0xFF1CB5B5),
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Productos destacados - Carrusel rotando en banda blanca
            Text(
                text = "Productos Destacados",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 24.dp),
                color = Color(0xFF333333)
            )
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .background(Color.White)
                    .padding(12.dp)
            ) {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer(translationX = offsetX.value),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)
                ) {
                    items(listOf(
                        R.drawable.iphone14, 
                        R.drawable.ipad, 
                        R.drawable.ps5, 
                        R.drawable.xbox,
                        R.drawable.laptop,
                        R.drawable.tv,
                        R.drawable.reloj,
                        R.drawable.audifonos,
                        R.drawable.air_jordan,
                        R.drawable.casa_juegos,
                        R.drawable.iphone14, 
                        R.drawable.ipad, 
                        R.drawable.ps5, 
                        R.drawable.xbox,
                        R.drawable.laptop,
                        R.drawable.tv,
                        R.drawable.reloj,
                        R.drawable.audifonos,
                        R.drawable.air_jordan,
                        R.drawable.casa_juegos,
                        R.drawable.iphone14, 
                        R.drawable.ipad, 
                        R.drawable.ps5, 
                        R.drawable.xbox,
                        R.drawable.laptop,
                        R.drawable.tv,
                        R.drawable.reloj,
                        R.drawable.audifonos,
                        R.drawable.air_jordan,
                        R.drawable.casa_juegos
                    )) { imageId ->
                        Image(
                            painter = painterResource(id = imageId),
                            contentDescription = "Producto",
                            modifier = Modifier.size(100.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }

            // Colaboradores
            Text(
                text = "Colaboradores",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 20.dp),
                color = Color(0xFF333333)
            )
            
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
            ) {
                items(listOf(R.drawable.falabella, R.drawable.mercado_libre_1, R.drawable.logo_paris)) { imageId ->
                    Image(
                        painter = painterResource(id = imageId),
                        contentDescription = "Colaborador",
                        modifier = Modifier.size(100.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            // Botón
            Button(
                onClick = onNavigateToProducts,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .padding(horizontal = 24.dp)
                    .size(height = 56.dp, width = 200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1CB5B5)
                ),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text(
                    "Ver Productos",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

