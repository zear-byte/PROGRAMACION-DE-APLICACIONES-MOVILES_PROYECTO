package com.ejemplo.sistemamonitoreo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Enlazamos el código con los botones del diseño
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val etUser = findViewById<EditText>(R.id.etUser)

        // 2. Acción al hacer clic
        btnLogin.setOnClickListener {
            val usuario = etUser.text.toString()
            if (usuario.isNotEmpty()) {
                Toast.makeText(this, "Bienvenido, $usuario", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Por favor, ingrese su ID", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // --- LÓGICA DE SEGURIDAD PARA EL AVANCE ---

    // Este método se ejecuta cuando el usuario sale de la app o recibe una llamada
    override fun onPause() {
        super.onPause()
        // Aquí simulamos la protección de datos que pide tu proyecto
        println("SEGURIDAD: La aplicación ha perdido el foco, protegiendo datos...")
        Toast.makeText(this, "Sesión protegida por inactividad", Toast.LENGTH_LONG).show()
    }
}