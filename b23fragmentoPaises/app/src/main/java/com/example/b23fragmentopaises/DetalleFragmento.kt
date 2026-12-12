package com.example.b23fragmentopaises

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetalleFragment : Fragment(R.layout.fragment_detalle) {

    private var tvNombrePais: TextView? = null
    private var ivBandera: ImageView? = null
    private var tvCapital: TextView? = null
    private var tvPoblacion: TextView? = null
    private var tvSuperficie: TextView? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tvNombrePais = view.findViewById(R.id.tvNombrePais)
        ivBandera = view.findViewById(R.id.ivBandera)
        tvCapital = view.findViewById(R.id.tvCapital)
        tvPoblacion = view.findViewById(R.id.tvPoblacion)
        tvSuperficie = view.findViewById(R.id.tvSuperficie)
    }

    fun mostrarDatos(pais: Pais) {
        tvNombrePais?.text = pais.nombre
        ivBandera?.setImageResource(pais.banderaResId)
        tvCapital?.text = "Capital: ${pais.capital}"
        tvPoblacion?.text = "Población: ${pais.poblacion}"
        tvSuperficie?.text = "Superficie: ${pais.superficie}"
    }
}
