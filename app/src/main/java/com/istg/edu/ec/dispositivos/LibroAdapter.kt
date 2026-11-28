package com.istg.edu.ec.dispositivos

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class LibroAdapter(
    private val context: Context,
    private val libros: List<Libro>
) : BaseAdapter() {

    private class ViewHolder(v: View) {
        val ivPortada: ImageView =
            v.findViewById(R.id.ivPortada)

        val tvTitulo: TextView =
            v.findViewById(R.id.tvTitulo)

        val tvAutor: TextView =
            v.findViewById(R.id.tvAutor)
    }

    override fun getCount(): Int {
        return libros.size
    }

    override fun getItem(position: Int): Libro {
        return libros[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View {

        val celda: View
        val holder: ViewHolder

        if (convertView == null) {

            celda = LayoutInflater.from(context)
                .inflate(R.layout.item_libro, parent, false)

            holder = ViewHolder(celda)
            celda.tag = holder

        } else {

            celda = convertView
            holder = convertView.tag as ViewHolder
        }

        val libro = libros[position]

        holder.ivPortada.setImageResource(libro.portada)
        holder.tvTitulo.text = libro.titulo
        holder.tvAutor.text = libro.autor

        return celda
    }
}
