package com.example.b012gettingresults

import android.content.Intent
import android.os.Bundle
import android.text.InputFilter
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var editTextDate: EditText
    private lateinit var editTextTime: EditText
    private lateinit var button: Button
    private lateinit var resultado: TextView

    // Variable para llevar la cuenta de pulsaciones
    private var contador = 0

    companion object {
        private const val KEY_CONTADOR = "key_contador"
        private const val KEY_RESULTADO = "key_resultado"
        private const val KEY_DATE = "key_date"
        private const val KEY_TIME = "key_time"
    }

    private val activityResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val textoRecibido = data?.getStringExtra("cadena") ?: ""
            // Mostramos la cadena recibida en mayúsculas y el total de clics
            resultado.text = "Resultado: ${textoRecibido.uppercase()} | Clics: $contador"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editTextDate = findViewById(R.id.editTextDate)
        editTextTime = findViewById(R.id.editTextTime)
        button = findViewById(R.id.button)
        resultado = findViewById(R.id.textView)

        // Forzar a que todo lo que escriba el usuario se convierta a MAYÚSCULAS automáticamente
        editTextDate.filters = arrayOf(InputFilter.AllCaps())
        editTextTime.filters = arrayOf(InputFilter.AllCaps())

        // Solo cargamos la fecha/hora actual la PRIMERA VEZ (evita sobrescribir al girar)
        if (savedInstanceState == null) {
            editTextDate.setText(java.time.LocalDate.now().toString())
            editTextTime.setText(java.time.LocalTime.now().toString())
        }

        button.setOnClickListener {
            // Incrementar contador en cada clic
            contador++

            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("date", editTextDate.text.toString().uppercase())
                putExtra("time", editTextTime.text.toString().uppercase())
            }

            activityResultLauncher.launch(intent)
        }
    }

    // Se ejecuta antes de destruir la actividad (al girar la pantalla)
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CONTADOR, contador)
        outState.putString(KEY_RESULTADO, resultado.text.toString())
        outState.putString(KEY_DATE, editTextDate.text.toString().uppercase())
        outState.putString(KEY_TIME, editTextTime.text.toString().uppercase())
    }

    // Se ejecuta al recrear la actividad para restaurar los valores
    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        contador = savedInstanceState.getInt(KEY_CONTADOR, 0)
        resultado.text = savedInstanceState.getString(KEY_RESULTADO, "")
        editTextDate.setText(savedInstanceState.getString(KEY_DATE, "").uppercase())
        editTextTime.setText(savedInstanceState.getString(KEY_TIME, "").uppercase())
    }
}