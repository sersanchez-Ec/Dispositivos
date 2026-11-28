package com.istg.edu.ec.dispositivos

import android.os.Bundle
import android.widget.ListView
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Lista de dispositivos
        val lvDispositivos =
            findViewById<ListView>(R.id.lvDispositivos)

        val adaptadorDispositivos = DispositivoAdapter(
            this,
            Catalogo.dispositivos
        )

        lvDispositivos.adapter = adaptadorDispositivos
        lvDispositivos.setOnItemClickListener { _, _, position, _ ->

            val dispositivo = adaptadorDispositivos.getItem(position)

            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, dispositivo.nombre)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, dispositivo.descripcion)
                putExtra(DetalleActivity.EXTRA_ICONO, dispositivo.icono)
            }

            startActivity(intent)
        }

        // Cuadricula de libros
        val gvLibros =
            findViewById<GridView>(R.id.gvLibros)

        val adaptadorLibros = LibroAdapter(
            this,
            CatalogoLibros.libros
        )

        gvLibros.adapter = adaptadorLibros
    }
}
