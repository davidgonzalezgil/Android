package com.example.calendarpicker

import android.os.Bundle
import android.widget.Button
import android.widget.CalendarView
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private lateinit var button: Button
    private lateinit var editText: EditText
    private lateinit var editText2: EditText
    private lateinit var calendarView: CalendarView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        button = findViewById(R.id.button)
        editText = findViewById(R.id.editText)
        editText2 = findViewById(R.id.editText2)
        calendarView = findViewById(R.id.calendarView)

        // 1. Al tocar un día en el calendario, lo pone en el primer EditText
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val fechaSeleccionada = "$dayOfMonth/${month + 1}/$year"
            editText.setText(fechaSeleccionada)
        }

        // 2. Al pulsar el botón, lee la fecha de editText2 (dd/mm/yyyy) y mueve el calendario
        button.setOnClickListener {
            val textoIngresado = editText2.text.toString().trim()
            val partes = textoIngresado.split("/")

            if (partes.size == 3) {
                val dia = partes[0].toIntOrNull()
                val mes = partes[1].toIntOrNull()
                val anio = partes[2].toIntOrNull()

                if (dia != null && mes != null && anio != null &&
                    dia in 1..31 && mes in 1..12 && anio > 1900
                ) {
                    val calendar = Calendar.getInstance()
                    calendar.set(anio, mes - 1, dia) // En Calendar, enero es 0 (mes - 1)

                    // Mueve el CalendarView a esa fecha (en milisegundos)
                    calendarView.date = calendar.timeInMillis
                    editText.setText("$dia/$mes/$anio")
                } else {
                    Toast.makeText(this, "Fecha inválida", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Usa el formato dd/mm/yyyy", Toast.LENGTH_SHORT).show()
            }
        }
    }
}