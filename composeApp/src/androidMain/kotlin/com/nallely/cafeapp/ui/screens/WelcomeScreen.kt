package com.nallely.cafeapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nallely.cafeapp.R

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPasswordClick: () -> Unit
) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // Fondo de café
        Image(
            painter = painterResource(R.drawable.cafe_fondo),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Gradiente oscuro encima
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xAA000000),
                            Color(0xFF1A1A1A)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Spacer(modifier = Modifier.height(90.dp))

            // Logo
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.size(260.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Título
            Text(
                text = "Lunch-Up",
                fontSize = 36.sp,
                color = Color.White
            )

            // Subtítulo
            Text(
                text = "Tus platillos favoritos entre clases",
                color = Color.LightGray
            )

            Spacer(modifier = Modifier.height(60.dp))

            // BOTÓN INICIAR SESIÓN
            Button(
                onClick = onLoginClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(40.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6D4C41)
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 6.dp
                )
            ) {

                Text(
                    text = "Iniciar sesión",
                    color = Color.White,
                    fontSize = 16.sp
                )

            }

            Spacer(modifier = Modifier.height(16.dp))

            // BOTÓN GLASS / TRANSLÚCIDO
            Button(
                onClick = onRegisterClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(40.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White.copy(alpha = 0.15f)
                ),
                border = BorderStroke(
                    1.dp,
                    Color.White.copy(alpha = 0.4f)
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 0.dp
                )
            ) {

                Text(
                    text = "Registrarse",
                    color = Color.White,
                    fontSize = 16.sp
                )

            }

            Spacer(modifier = Modifier.height(18.dp))

            // Recuperar contraseña
            TextButton(
                onClick = onForgotPasswordClick
            ) {

                Text(
                    text = "¿Olvidaste tu contraseña?",
                    color = Color(0xFFD7CCC8)
                )

            }
        }
    }
}