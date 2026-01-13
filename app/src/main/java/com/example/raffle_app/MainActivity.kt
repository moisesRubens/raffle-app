package com.example.raffle_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Home()
        }
    }
}

@Composable
fun Home() {

    val participantes = listOf(
        "Lucas", "Thiago", "Silva", "Humberto", "Tobias", "Caique"
    )

    var vencedores by remember { mutableStateOf<List<String>>(emptyList()) }

    fun sortear() {
        val sorteio = participantes.shuffled().take(2)
        vencedores = sorteio
    }

    Column(
        Modifier.fillMaxSize().background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = "App de Sorteio",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(50.dp)
        )

        Button(
            onClick = {
                sortear()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red
            ),
            modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 20.dp)
        ) {
            Text(
                text = "Realizar Sorteio",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Vencedores do Sorteio",
            fontSize = 18.sp,
            color = Color.Blue
        )

        if(vencedores.isNotEmpty()) {
            vencedores.forEachIndexed{index, vencedor ->
                Text(
                    text = "Vencedor ${index+1}: ${vencedor}",
                    fontSize = 18.sp,
                    color = Color.Blue,
                    fontWeight = FontWeight.Bold
                )
            }
        }

    }

}

@Preview
@Composable
private fun HomePreview() {
    Home()
}
