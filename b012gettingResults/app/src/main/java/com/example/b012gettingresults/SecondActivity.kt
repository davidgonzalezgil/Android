package com.example.b012gettingresults

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent

class SecondActivity : AppCompatActivity() {

    private lateinit var textDate: TextView
    private lateinit var textTime: TextView
    private lateinit var button: Button
    private lateinit var resultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //pillar elemntos por su id
        textDate = findViewById(R.id.textView3)
        textTime = findViewById(R.id.textView4)
        button = findViewById(R.id.button2)
        resultado = findViewById(R.id.textView5)

        //carga la cadena completa en resultado
        val cadena = "HOY ES "+intent.getStringExtra("date") + "---" +
                intent.getStringExtra("time")
        resultado.setText(cadena)
        //carga la fecha y la hora regresadas
        textDate.setText(intent.getStringExtra("date"))
        textTime.setText(intent.getStringExtra("time"))

        //preparar el listener para el boton???
        button.setOnClickListener {
            val intent = Intent()
            intent.putExtra("cadena", cadena)
            setResult(RESULT_OK, intent)
            finish()
        }
    }
}