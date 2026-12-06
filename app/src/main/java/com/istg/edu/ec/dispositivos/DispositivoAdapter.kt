package com.istg.edu.ec.dispositivos

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class DispositivoAdapter(
    private val datos: MutableList<Dispositivo>,
    private val alTocar: (Dispositivo) -> Unit,
    private val alEliminar: (Dispositivo) -> Unit
) : RecyclerView.Adapter<DispositivoAdapter.DispositivoViewHolder>() {

    class DispositivoViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val ivIcono: ImageView =
            itemView.findViewById(R.id.ivDispositivo)

        val tvNombre: TextView =
            itemView.findViewById(R.id.tvNombreDispositivo)

        val tvDescripcion: TextView =
            itemView.findViewById(R.id.tvDescripcionDispositivo)

        val tarjeta: MaterialCardView =
            itemView as MaterialCardView
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DispositivoViewHolder {

        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dispositivo_card, parent, false)

        return DispositivoViewHolder(vista)
    }

    override fun onBindViewHolder(
        holder: DispositivoViewHolder,
        position: Int
    ) {
        val dispositivo = datos[position]

        holder.ivIcono.setImageResource(dispositivo.icono)
        holder.tvNombre.text = dispositivo.nombre
        holder.tvDescripcion.text = dispositivo.descripcion

        // EJERCICIO 2: Tarjetas destacadas

        val nombre = dispositivo.nombre.lowercase()

        val esDestacado =
            nombre.contains("tablet") ||
                    nombre.contains("plegable") ||
                    nombre.contains("televisor") ||
                    nombre.contains("chromebook")

        if (esDestacado) {

            holder.tarjeta.strokeColor =
                Color.parseColor("#2196F3")

            holder.tarjeta.strokeWidth = 5

        } else {

            holder.tarjeta.strokeColor =
                Color.TRANSPARENT

            holder.tarjeta.strokeWidth = 0
        }

        // Clic normal: abrir detalle
        holder.itemView.setOnClickListener {
            alTocar(dispositivo)
        }

        // Pulsación larga: eliminar dispositivo
        holder.itemView.setOnLongClickListener {

            val posicion = holder.bindingAdapterPosition

            if (posicion != RecyclerView.NO_POSITION) {

                val eliminado = datos[posicion]

                datos.removeAt(posicion)
                notifyItemRemoved(posicion)

                alEliminar(eliminado)
            }

            true
        }
    }

    override fun getItemCount(): Int {
        return datos.size
    }

    // Agregar dispositivo al inicio
    fun agregarDispositivo(dispositivo: Dispositivo) {

        datos.add(0, dispositivo)

        notifyItemInserted(0)
    }
}
