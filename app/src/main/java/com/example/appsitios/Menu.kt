package com.example.appsitios

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun myMenu() {
    var opcion by remember { mutableIntStateOf(0) }

    val titulos = listOf("INICIO", "SITIOS", "DETALLES", "INFO")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDCECEF))
    ) {
        Text(
            text = "DESCUBRE HONDURAS",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF087BB6))
                .padding(18.dp),
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            menu2(opcion)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .background(Color(0xFF00BEC5))
        ) {
            titulos.forEachIndexed { index, titulo ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable { opcion = index }
                        .background(
                            if (opcion == index) Color(0xFF087BB6)
                            else Color(0xFF00BEC5)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = titulo,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
