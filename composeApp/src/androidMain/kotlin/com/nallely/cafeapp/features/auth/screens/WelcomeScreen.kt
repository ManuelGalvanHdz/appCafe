package com.nallely.cafeapp.features.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.nallely.cafeapp.R

private val CoffeeDark = Color(0xFF6C5042)
private val CoffeeLight = Color(0xFF6D4C41)
private val Cream = Color(0xFFF5EFE6)

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPasswordClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
    ) {

        CoffeeCurvedBackground()

        WelcomeContent(
            onLoginClick,
            onRegisterClick,
            onForgotPasswordClick
        )
    }
}

@Composable
private fun CoffeeCurvedBackground() {

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(460.dp) // un poco más alto para mejor proporción
    ) {

        val path = Path().apply {

            lineTo(0f, size.height * 0.75f)

            quadraticBezierTo(
                size.width / 2,
                size.height * 0.95f,
                size.width,
                size.height * 0.75f
            )

            lineTo(size.width, 0f)
            close()
        }

        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(CoffeeDark, CoffeeLight)
            )
        )
    }
}

@Composable
private fun WelcomeContent(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPasswordClick: () -> Unit
) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // LOGO Centrado
        Card(
            shape = CircleShape,
            elevation = CardDefaults.cardElevation(25.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 250.dp) // 🔥 aquí controlas la posición exacta
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_lunch),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(240.dp)
                    .padding(36.dp)
            )
        }

        //  BOTONES ABAJO
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 32.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Button(
                onClick = onLoginClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CoffeeDark)
            ) {
                Text("Iniciar sesión", color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onRegisterClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.5.dp, CoffeeDark)
            ) {
                Text("Registrarse", color = CoffeeDark)
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = onForgotPasswordClick) {
                Text(
                    "¿Olvidaste tu contraseña?",
                    color = CoffeeDark.copy(alpha = 0.7f)
                )
            }
        }
    }
}