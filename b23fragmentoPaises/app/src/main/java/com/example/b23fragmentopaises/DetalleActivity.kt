package com.example.b23fragmentopaises

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        // recuperamos el pais enviado desde el mainactivity
        val pais = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("PAIS_EXTRA", Pais::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("PAIS_EXTRA") as? Pais
        }

        // pasamos los datos al fragmento de esta pantalla
        if (pais != null) {
            val fragment = supportFragmentManager.findFragmentById(R.id.fragment_detalle_movil) as? DetalleFragment
            fragment?.mostrarDatos(pais)
        }
    }
}