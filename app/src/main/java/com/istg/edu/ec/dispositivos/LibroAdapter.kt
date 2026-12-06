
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

    // ViewHolder: conserva las referencias de cada celda
    private class ViewHolder(view: View) {

        val ivPortada: ImageView =
            view.findViewById(R.id.ivPortada)

        val tvTitulo: TextView =
            view.findViewById(R.id.tvTitulo)

        val tvAutor: TextView =
            view.findViewById(R.id.tvAutor)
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
        parent: ViewGroup
    ): View {

        val celda: View
        val holder: ViewHolder

        if (convertView == null) {

            // Crear una nueva celda solamente cuando sea necesario
            celda = LayoutInflater.from(context)
                .inflate(R.layout.item_libro, parent, false)

            holder = ViewHolder(celda)

            // Guardar ViewHolder en el tag
            celda.tag = holder

        } else {

            // Reutilizar la celda existente
            celda = convertView
            holder = convertView.tag as ViewHolder
        }

        // Obtener información del libro
        val libro = getItem(position)

        // Actualizar todos los componentes
        holder.ivPortada.setImageResource(libro.portada)
        holder.tvTitulo.text = libro.titulo
        holder.tvAutor.text = libro.autor

        return celda
    }
}
