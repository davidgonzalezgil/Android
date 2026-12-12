package com.example.b10cardview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AnimeAdapter(
    private val items: List<Anime>,
    private val onItemClick: (Anime) -> Unit,
    private val onItemLongClick: (Int) -> Unit
) : RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder>() {

    override fun getItemCount(): Int = items.size

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): AnimeViewHolder {
        val v = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.anime_card, viewGroup, false)
        return AnimeViewHolder(v)
    }

    override fun onBindViewHolder(viewHolder: AnimeViewHolder, position: Int) {
        val item = items[position]
        viewHolder.imagen.setImageResource(item.imagen)
        viewHolder.nombre.text = item.nombre
        viewHolder.visitas.text = "Visitas: ${item.visitas}"

        viewHolder.itemView.setOnClickListener {
            val posActual = viewHolder.bindingAdapterPosition
            if (posActual != RecyclerView.NO_POSITION) {
                onItemClick(items[posActual])
            }
        }

        // para capturar la pulsación corta
        viewHolder.itemView.setOnLongClickListener {
            val posActual = viewHolder.bindingAdapterPosition
            if (posActual != RecyclerView.NO_POSITION) {
                onItemLongClick(posActual)
            }
            true
        }
    }

    class AnimeViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val imagen: ImageView = v.findViewById(R.id.imagen)
        val nombre: TextView = v.findViewById(R.id.nombre)
        val visitas: TextView = v.findViewById(R.id.visitas)
    }
}