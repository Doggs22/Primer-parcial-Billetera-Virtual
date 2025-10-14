package com.example.billeteravirtual

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.billeteravirtual.ui.theme.BilleteraVirtualTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComprobantePage(montoRetirado: Double, saldoActual: Double) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Comprobante de Retiro") },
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
            Text(text = "Retiro exitoso ✅", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Has retirado: $${montoRetirado}")
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Saldo restante: $${saldoActual}")
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ComprobantePagePreview() {
    BilleteraVirtualTheme {
        ComprobantePage(
            montoRetirado = 250.0,
            saldoActual = 750.0
        )
    }
}