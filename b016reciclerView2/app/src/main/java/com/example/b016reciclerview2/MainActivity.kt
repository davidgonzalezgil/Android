package com.example.b016reciclerview2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    // Instanciación del ViewModel mediante KTX
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adaptador: MiAdaptador
    private lateinit var button: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var editText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Inicializamos el adaptador pasando la acción a realizar al pulsar (eliminar)
        adaptador = MiAdaptador { posicion ->
            viewModel.eliminarPais(posicion) // Llamamos al método en el ViewModel
        }
        recyclerView.adapter = adaptador



        // Observamos el estado expuesto por el ViewModel
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.paises.collect { listaActualizada ->
                    adaptador.actualizarLista(listaActualizada)
                }
            }
        }

        button = findViewById(R.id.button)
        editText = findViewById(R.id.editTextText)

        button.setOnClickListener {
            val nuevoPais = editText.text.toString()
            viewModel.agregarPais(nuevoPais) // Llamamos al método en el ViewModel
        }
    }
}