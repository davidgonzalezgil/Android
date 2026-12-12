package com.example.b23fragmentopaises

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class MainActivity : AppCompatActivity(), ListaFragment.OnPaisSeleccionadoListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onPaisSeleccionado(pais: Pais) {
        // comprobamos si existe el fragmento detalle en la pantalla actual
        val fragmentDetalle = supportFragmentManager.findFragmentById(R.id.fragment_detalle) as? DetalleFragment

        if (fragmentDetalle != null) {
            // estamos en tablet, actualizamos el fragmento directamente
            fragmentDetalle.mostrarDatos(pais)
        } else {
            // estamos en movil, abrimos la segunda actividad pasando el pais
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("PAIS_EXTRA", pais)
            startActivity(intent)
        }
    }
}