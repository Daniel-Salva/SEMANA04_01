package com.example.semana04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.semana04.ui.theme.Semana04Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Semana04Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RegistroScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun RegistroScreen(modifier: Modifier = Modifier) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var suscribir by rememberSaveable { mutableStateOf(false) }
    var resultado by rememberSaveable { mutableStateOf("") }

    val morado = Color(0xFF6A1B9A) // Morado bonito

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Titulo en morado
        Text(
            "Registro rápido",
            style = MaterialTheme.typography.titleLarge.copy(
                color = morado,
                fontSize = 24.sp
            )
        )

        // Campo reutilizable para nombre
        LabelAndField(
            label = "Nombre",
            value = nombre,
            onValueChange = { nombre = it }
        )

        // Campo reutilizable para correo
        LabelAndField(
            label = "Correo",
            value = correo,
            onValueChange = { correo = it }
        )

        // Switch (deslizable)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = suscribir,
                onCheckedChange = { suscribir = it }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Suscribirme al boletín")
        }

        // Botón morado
        Button(
            onClick = {
                resultado = "Nombre: $nombre\nCorreo: $correo\nSuscrito: $suscribir"
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = morado,
                contentColor = Color.White
            )
        ) {
            Text("Registrar")
        }

        // Resultado
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0D7F7))
                .border(1.dp, Color.Gray)
                .padding(8.dp)
        ) {
            Text(resultado.ifEmpty { "RESULTADO -" })
        }
    }
}

@Composable
fun LabelAndField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroPreview() {
    Semana04Theme {
        RegistroScreen()
    }
}
