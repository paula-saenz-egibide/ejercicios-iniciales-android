package paula.saenz.ejercicios.Ejercicio1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import paula.saenz.ejercicios.Ejercicio2.Ejercicio2
import paula.saenz.ejercicios.R

class Ejercicio1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar?.title = "Ejercicio 1"
        // Referencias
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val sEdad = findViewById<CheckBox>(R.id.sEdad)

        val edCocacola = findViewById<EditText>(R.id.edCocacola)
        val edKasLimon = findViewById<EditText>(R.id.edKasLimon)
        val edKasNaranja = findViewById<EditText>(R.id.edKasNaranja)
        val edRedBull = findViewById<EditText>(R.id.edRedBull)
        val edCerveza = findViewById<EditText>(R.id.edCerveza)
        val edVino = findViewById<EditText>(R.id.edVino)

        val bCalcular = findViewById<Button>(R.id.bCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        bCalcular.setOnClickListener {

            val nombre = etNombre.text.toString().trim()

            //Nombre obligatorio
            if (nombre.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_nombre_obligatorio), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cantidades (si está vacío → 0)
            val coca = edCocacola.text.toString().toIntOrNull() ?: 0
            val kasLimon = edKasLimon.text.toString().toIntOrNull() ?: 0
            val kasNaranja = edKasNaranja.text.toString().toIntOrNull() ?: 0
            val redBull = edRedBull.text.toString().toIntOrNull() ?: 0
            val cerveza = edCerveza.text.toString().toIntOrNull() ?: 0
            val vino = edVino.text.toString().toIntOrNull() ?: 0

            // Si compra alcohol → debe ser mayor de edad
            if ((cerveza > 0 || vino > 0) && !sEdad.isChecked) {
                Toast.makeText(this, getString(R.string.error_mayor_edad), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Precios
            val precioCoca = 0.57
            val precioKas = 0.54
            val precioRedBull = 1.25
            val precioCerveza = 0.62
            val precioVino = 3.21

            var total = 0.0
            var lista = "Lista de compra:\n"

            if (coca > 0) {
                lista += "Coca Cola x$coca\n"
                total += coca * precioCoca
            }

            if (kasLimon > 0) {
                lista += "Kas limón x$kasLimon\n"
                total += kasLimon * precioKas
            }

            if (kasNaranja > 0) {
                lista += "Kas naranja x$kasNaranja\n"
                total += kasNaranja * precioKas
            }

            if (redBull > 0) {
                lista += "Red Bull x$redBull\n"
                total += redBull * precioRedBull
            }

            if (cerveza > 0) {
                lista += "Cerveza x$cerveza\n"
                total += cerveza * precioCerveza
            }

            if (vino > 0) {
                lista += "Vino x$vino\n"
                total += vino * precioVino
            }

            lista += "\nTOTAL: %.2f €".format(total)

            tvResultado.text = lista

            val intent = Intent(this, Ejercicio2::class.java)
            intent.putExtra("LISTA_COMPRA", lista) // Enviamos el string de la lista
            intent.putExtra("TOTAL_PAGO", total)    // Enviamos el total numérico
            startActivity(intent)
        }
    }
}