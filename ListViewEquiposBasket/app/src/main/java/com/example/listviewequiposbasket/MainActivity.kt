package com.example.listviewequiposbasket

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var button: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listView = findViewById(R.id.listView)
        val equipoRepository = EquipoRepository()
        val adaptadorEquipo = AdaptadorEquipo(
            this,
            R.layout.equipo,
            equipoRepository.lista
        )
        listView.adapter = adaptadorEquipo

        button = findViewById(R.id.button)
        button.setOnClickListener {
            val nombre = findViewById<TextView>(R.id.nombre)
            val ciudad = findViewById<TextView>(R.id.ciudad)
            val pais = findViewById<TextView>(R.id.pais)
            val fundacion = findViewById<TextView>(R.id.fundacion)
            val imagen = findViewById<ImageView>(R.id.logo)

            val equipo = Equipo(
                nombre = nombre.text.toString(),
                ciudad = ciudad.text.toString(),
                pais = pais.text.toString(),
                fundacion = fundacion.text.toString().toIntOrNull() ?: 0,
                idImage = R.drawable.avatar_7
            )
            adaptadorEquipo.addEquipo(equipo)
        }
    }
}