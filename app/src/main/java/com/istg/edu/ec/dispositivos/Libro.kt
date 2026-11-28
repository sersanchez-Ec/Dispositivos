package com.istg.edu.ec.dispositivos

import androidx.annotation.DrawableRes

data class Libro(
    val titulo: String,
    val autor: String,
    @DrawableRes val portada: Int
)

object CatalogoLibros {

    val libros = listOf(
        Libro("Don Quijote de la Mancha", "Miguel de Cervantes", R.drawable.libro1),
        Libro("El principito", "Antoine de Saint-Exupéry", R.drawable.libro2),
        Libro("La Odisea", "Homero", R.drawable.libro3),
        Libro("Drácula", "Bram Stoker", R.drawable.libro4),
        Libro("Frankenstein", "Mary Shelley", R.drawable.libro5),
        Libro("Orgullo y prejuicio", "Jane Austen", R.drawable.libro6)
    )
}