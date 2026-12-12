package com.example.b23fragmentopaises

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment

class ListaFragment : Fragment(R.layout.fragment_lista) {

    // interfaz para avisar a la actividad cuando se pulsa un pais
    interface OnPaisSeleccionadoListener {
        fun onPaisSeleccionado(pais: Pais)
    }

    private var listener: OnPaisSeleccionadoListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnPaisSeleccionadoListener) {
            listener = context
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listView = view.findViewById<ListView>(R.id.listViewPaises)

        // sacamos solo los nombres para mostrarlos en la lista
        val nombres = DatosPaises.lista.map { it.nombre }

        val adaptador = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            nombres
        )
        listView.adapter = adaptador

        // detectamos el clic en un elemento de la lista
        listView.setOnItemClickListener { _, _, position, _ ->
            val paisElegido = DatosPaises.lista[position]
            listener?.onPaisSeleccionado(paisElegido)
        }
    }
}