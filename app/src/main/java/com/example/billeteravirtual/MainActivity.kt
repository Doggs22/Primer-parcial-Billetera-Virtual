package com.example.billeteravirtual

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.*

import com.example.billeteravirtual.ui.theme.BilleteraVirtualTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BilleteraVirtualTheme {
                val navController = rememberNavController()
                var saldo by rememberSaveable { mutableStateOf(1000.0) }

                NavHost(navController, startDestination = "principal") {
                    composable("principal") {
                        BilleteraPage(navController, saldoActual = saldo) { montoRetirado ->
                            saldo = saldo - montoRetirado
                            navController.navigate("comprobante/$montoRetirado")
                        }
                    }
                    composable("comprobante/{monto}") { backStackEntry ->
                        val monto = backStackEntry.arguments?.getString("monto")?.toDoubleOrNull() ?: 0.0
                        val saldo = backStackEntry.arguments?.getString("saldo")?.toDoubleOrNull() ?: 0.0
                        ComprobantePage(montoRetirado = monto, saldoActual = saldo)
                    }
                }
            }
        }
    }
}

