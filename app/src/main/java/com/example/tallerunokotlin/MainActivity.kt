package com.example.tallerunokotlin

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tallerunokotlin.ui.theme.TallerUnoKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TallerUnoKotlinTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }

        // Pruebas de Decimal -> Binario
        Log.d("MainActivity", "=== Decimal a Binario ===")
        val dec1 = 10
        val dec2 = 7
        Log.d("MainActivity", "$dec1 en binario = ${decimalABinario(dec1)}")
        Log.d("MainActivity", "$dec2 en binario = ${decimalABinario(dec2)}")

        // Pruebas de Binario -> Decimal
        Log.d("MainActivity", "=== Binario a Decimal ===")
        val bin1 = "1010"
        val bin2 = "111"
        Log.d("MainActivity", "$bin1 en decimal = ${binarioADecimal(bin1)}")
        Log.d("MainActivity", "$bin2 en decimal = ${binarioADecimal(bin2)}")
    }

    // Función recursiva: Decimal -> Binario
    fun decimalABinario(n: Int): String {
        if (n == 0) return "0"
        if (n == 1) return "1"
        return decimalABinario(n / 2) + (n % 2).toString()
    }

    // Función recursiva: Binario -> Decimal
    fun binarioADecimal(binario: String): Int {
        if (binario.length == 1) {
            return if (binario[0] == '1') 1 else 0
        }
        val primerDigito = if (binario[0] == '1') 1 else 0
        val potencia = binario.length - 1
        return primerDigito * (1 shl potencia) + binarioADecimal(binario.substring(1))
    }

}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TallerUnoKotlinTheme {
        Greeting("Android")
    }
}