package com.istg.edu.ec.dispositivos

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_DESCRIPCION = "extra_descripcion"
        const val EXTRA_ICONO = "extra_icono"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val ivIcono = findViewById<ImageView>(
            R.id.ivIconoDetalle
        )

        val tvNombre = findViewById<TextView>(
            R.id.tvNombreDetalle
        )

        val tvDescripcion = findViewById<TextView>(
            R.id.tvDescripcionDetalle
        )

        val btnVolver = findViewById<Button>(
            R.id.btnVolver
        )

        // Recibir información del dispositivo
        val nombre = intent.getStringExtra(EXTRA_NOMBRE)
        val descripcion = intent.getStringExtra(EXTRA_DESCRIPCION)
        val icono = intent.getIntExtra(EXTRA_ICONO, 0)

        // Mostrar información
        tvNombre.text = nombre ?: "Dispositivo"
        tvDescripcion.text =
            descripcion ?: "Sin descripción disponible"

        if (icono != 0) {
            ivIcono.setImageResource(icono)
        }

        // Título de la pantalla
        supportActionBar?.title = "Detalle del dispositivo"

        // Botón para regresar
        btnVolver.setOnClickListener {
            finish()
        }
    }
}
