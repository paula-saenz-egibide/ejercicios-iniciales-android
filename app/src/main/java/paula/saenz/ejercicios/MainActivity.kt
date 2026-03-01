package paula.saenz.ejercicios

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import paula.saenz.ejercicios.Ejercicio1.Ejercicio1
import paula.saenz.ejercicios.Ejercicio2.Ejercicio2
import paula.saenz.ejercicios.Ejercicio3.Ejercicio3

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnEj1 = findViewById<Button>(R.id.btnEj1)
        val btnEj2 = findViewById<Button>(R.id.btnEj2)
        val btnEj3 = findViewById<Button>(R.id.btnEj3)

        btnEj1.setOnClickListener {
            val intent = Intent(this, Ejercicio1::class.java)
            startActivity(intent)
        }

        btnEj2.setOnClickListener {
             val intent = Intent(this, Ejercicio2::class.java)
             startActivity(intent)
         }

         btnEj3.setOnClickListener {
             val intent = Intent(this, Ejercicio3::class.java)
             startActivity(intent)
         }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}