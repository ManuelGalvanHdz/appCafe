package com.nallely.cafeapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ProductoMenu(
    val nombre: String,
    val descripcion: String,
    val precio: String,
    val emoji: String
)

@Composable
fun MenuScreen() {

    val categorias = listOf(
        "🍳 Desayunos",
        "🥪 Snacks",
        "🥤 Bebidas",
        "🍰 Postres"
    )

    val productos = listOf(
        ProductoMenu(
            "Torta de jamón",
            "Pan con jamón y queso",
            "$35",
            "🥪"
        ),
        ProductoMenu(
            "Chilaquiles",
            "Con salsa roja y queso",
            "$45",
            "🍳"
        ),
        ProductoMenu(
            "Café americano",
            "Café negro caliente",
            "$20",
            "☕"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2C1B18))
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {

                Text(
                    text = "☕ Lunch-Up",
                    color = Color(0xFFD7CCC8),
                    fontSize = 20.sp
                )

                Text(
                    text = "Buenos días, José",
                    color = Color.White,
                    fontSize = 24.sp
                )

            }

            Icon(
                Icons.Default.ShoppingCart,
                contentDescription = null,
                tint = Color.White
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        // BUSCADOR
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Buscar comida") },
            leadingIcon = {
                Icon(Icons.Default.Search, null)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFFD7CCC8),
                unfocusedBorderColor = Color(0x80FFFFFF)
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "CATEGORÍAS",
            color = Color.LightGray
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow {

            items(categorias) { categoria ->

                Card(
                    modifier = Modifier.padding(end = 10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF4E342E)
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {

                    Text(
                        text = categoria,
                        modifier = Modifier.padding(
                            horizontal = 16.dp,
                            vertical = 8.dp
                        ),
                        color = Color.White
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "HOY EN LA CAFETERÍA",
            color = Color.LightGray
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn {

            items(productos) { producto ->

                ProductoCard(producto)

            }

        }

    }

}

@Composable
fun ProductoCard(producto: ProductoMenu) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF3E2723)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = producto.emoji,
                fontSize = 32.sp
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = producto.nombre,
                    color = Color.White,
                    fontSize = 18.sp
                )

                Text(
                    text = producto.descripcion,
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

            }

            Column(
                horizontalAlignment = Alignment.End
            ) {

                Text(
                    text = producto.precio,
                    color = Color(0xFFD7CCC8),
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = {},
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6D4C41)
                    )
                ) {

                    Text("+", color = Color.White)

                }

            }

        }

    }

}