package paula.saenz.ejercicios.Ejercicio2

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import paula.saenz.ejercicios.R
import java.util.Calendar
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class Ejercicio2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar?.title = "Ejercicio 2"

        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val etTitular = findViewById<EditText>(R.id.etTitular)
        val etNumTarjeta = findViewById<EditText>(R.id.etNumTarjeta)
        val etMes = findViewById<EditText>(R.id.etMes)
        val etAnio = findViewById<EditText>(R.id.etAnio)
        val etCVV = findViewById<EditText>(R.id.etCVV)
        val bPagar = findViewById<Button>(R.id.bPagar)

        val listaRecibida = intent.getStringExtra("LISTA_COMPRA") ?: ""
        tvResultado.text = listaRecibida

        bPagar.setOnClickListener {
            val campos = listOf(etTitular, etNumTarjeta, etMes, etAnio, etCVV)

            // Limpiamos los fondos y eliminamos cualquier tint
            campos.forEach {
                it.backgroundTintList = null
                it.setBackgroundColor(Color.TRANSPARENT)
            }

            var error = false

            // 1. Validar Titular
            if (etTitular.text.toString().trim().isEmpty()) {
                etTitular.backgroundTintList = null
                etTitular.setBackgroundColor(Color.RED)
                error = true
            }

            // 2. Validar Número Tarjeta
            if (etNumTarjeta.text.toString().length != 16) {
                etNumTarjeta.backgroundTintList = null
                etNumTarjeta.setBackgroundColor(Color.RED)
                error = true
            }

            // 3. Validar CVV
            if (etCVV.text.toString().length != 3) {
                etCVV.backgroundTintList = null
                etCVV.setBackgroundColor(Color.RED)
                error = true
            }

            // 4. Validar Fecha
            val mesStr = etMes.text.toString()
            val anioStr = etAnio.text.toString()
            val mesInput = mesStr.toIntOrNull() ?: 0
            val anioInput = anioStr.toIntOrNull() ?: 0

            val calendar = Calendar.getInstance()
            val anioActual = calendar.get(Calendar.YEAR) % 100
            val mesActual = calendar.get(Calendar.MONTH) + 1

            if (mesStr.isEmpty() || anioStr.isEmpty() || mesInput !in 1..12 ||
                anioInput < anioActual || (anioInput == anioActual && mesInput <= mesActual)
            ) {
                etMes.backgroundTintList = null
                etAnio.backgroundTintList = null
                etMes.setBackgroundColor(Color.RED)
                etAnio.setBackgroundColor(Color.RED)
                error = true
            }

            if (error) {
                Toast.makeText(this, getString(R.string.toast_error_campos), Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, getString(R.string.toast_compra_exitosa), Toast.LENGTH_LONG).show()
            }
        }
    }
}