package com.example.billeteravirtual

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.billeteravirtual.ui.theme.BilleteraVirtualTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BilleteraPage(navController: NavController, saldoActual: Double, onRetiroExitoso: (Double) -> Unit) {
    var monto by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Billetera Virtual") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(20.dp)
        ) {
            Text(
                text = "Saldo disponible: $${saldoActual}",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = monto,
                onValueChange = { monto = it },
                label = { Text("Monto a retirar") }
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (mensajeError.isNotEmpty()) {
                Text(text = mensajeError, color = MaterialTheme.colorScheme.error)
                Spacer(modifier = Modifier.height(10.dp))
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val monto = monto.toDoubleOrNull()
                    if (monto == null || monto <= 0) {
                        mensajeError = "Ingrese un monto válido"
                    } else if (monto > saldoActual) {
                        mensajeError = "Saldo insuficiente"
                    } else {
                        mensajeError = ""
                        onRetiroExitoso(monto)
                    }
                }
            ) {
                Text("Retirar")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PrincipalPagePreview() {
    BilleteraVirtualTheme {
        BilleteraPage(
            navController = rememberNavController(),
            saldoActual = 1000.0,
            onRetiroExitoso = {}
        )
    }
}