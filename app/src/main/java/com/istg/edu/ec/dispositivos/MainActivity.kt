package com.istg.edu.ec.dispositivos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.GridView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private var esLista = false

    companion object {
        private const val CLAVE_MODO_LISTA = "modo_lista"
    }

    private lateinit var adaptador: DispositivoAdapter
    private lateinit var rvDispositivos: RecyclerView
    private lateinit var btnCambiarVista: Button
    private lateinit var tvTituloDispositivos: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Recuperar el modo anterior
        esLista = savedInstanceState?.getBoolean(
            CLAVE_MODO_LISTA,
            false
        ) ?: false

        // Referencias de las vistas
        rvDispositivos = findViewById(R.id.rvDispositivos)
        btnCambiarVista = findViewById(R.id.btnCambiarVista)
        tvTituloDispositivos = findViewById(R.id.tvTituloDispositivos)

        // Adaptador del catálogo
        adaptador = DispositivoAdapter(
            Catalogo.dispositivos.toMutableList(),

            alTocar = { dispositivo ->

                val intent = Intent(
                    this,
                    DetalleActivity::class.java
                ).apply {
                    putExtra(
                        DetalleActivity.EXTRA_NOMBRE,
                        dispositivo.nombre
                    )
                    putExtra(
                        DetalleActivity.EXTRA_DESCRIPCION,
                        dispositivo.descripcion
                    )
                    putExtra(
                        DetalleActivity.EXTRA_ICONO,
                        dispositivo.icono
                    )
                }

                startActivity(intent)
            },

            alEliminar = { dispositivo ->

                Toast.makeText(
                    this,
                    "${dispositivo.nombre} eliminado",
                    Toast.LENGTH_SHORT
                ).show()

                actualizarTitulo()
            }
        )

        rvDispositivos.adapter = adaptador

        // Aplicar modo inicial o restaurado
        aplicarModo()

        // Botón para cambiar entre lista y cuadrícula
        btnCambiarVista.setOnClickListener {
            esLista = !esLista
            aplicarModo()
        }

        // Botón para agregar dispositivo
        val btnAgregar = Button(this).apply {
            text = "Agregar dispositivo"
        }

        val contenedor = findViewById<android.widget.LinearLayout>(
            R.id.contenedorPrincipal
        )

        contenedor.addView(btnAgregar, 1)

        btnAgregar.setOnClickListener {

            val nuevoDispositivo = Dispositivo(
                "Nuevo dispositivo",
                "Dispositivo agregado al catálogo",
                R.drawable.ic_telefono
            )

            adaptador.agregarDispositivo(nuevoDispositivo)

            actualizarTitulo()

            rvDispositivos.scrollToPosition(0)

            Toast.makeText(
                this,
                "Dispositivo agregado correctamente",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Biblioteca de libros
        val gvLibros = findViewById<GridView>(R.id.gvLibros)

        val adaptadorLibros = LibroAdapter(
            this,
            CatalogoLibros.libros
        )

        gvLibros.adapter = adaptadorLibros

        // Mostrar contador inicial
        actualizarTitulo()
    }

    // Aplicar modo lista o cuadrícula
    private fun aplicarModo() {

        val columnas = resources.getInteger(
            R.integer.columnas_catalogo
        )

        if (esLista) {

            rvDispositivos.layoutManager =
                LinearLayoutManager(this)

            btnCambiarVista.text = "Cambiar a cuadrícula"

        } else {

            rvDispositivos.layoutManager =
                GridLayoutManager(this, columnas)

            btnCambiarVista.text = "Cambiar a lista"
        }
    }

    // Ejercicio de refuerzo 1: contador
    private fun actualizarTitulo() {

        tvTituloDispositivos.text =
            "Dispositivos (${adaptador.itemCount})"
    }

    // Conservar el modo al girar
    override fun onSaveInstanceState(outState: Bundle) {

        outState.putBoolean(
            CLAVE_MODO_LISTA,
            esLista
        )

        super.onSaveInstanceState(outState)
    }
}
