package com.example.b016reciclerview

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var textView: TextView
    private lateinit var recyclerView: RecyclerView
    private lateinit var button: Button
    private lateinit var editText: EditText

    private val countryRepo = country()
    private lateinit var adapter: MyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textView = findViewById(R.id.tvTitle)
        recyclerView = findViewById(R.id.recyclerView)
        button = findViewById(R.id.button)
        editText = findViewById(R.id.editTextText)

        countryRepo.countryRepo()

        adapter = MyAdapter(countryRepo.getCountryList(), countryRepo)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        button.setOnClickListener {
            val newCountryName = editText.text.toString().trim()

            if (newCountryName.isNotEmpty()) {
                // Obtiene la bandera según el texto introducido
                val emoji = countryRepo.obtenerBandera(newCountryName)
                val newCountry = CountryItem(newCountryName, emoji)

                adapter.addCountry(newCountry)
                editText.text.clear()
                recyclerView.smoothScrollToPosition(adapter.itemCount - 1)
            } else {
                Toast.makeText(this, "Escribe el nombre de un país", Toast.LENGTH_SHORT).show()
            }
        }
    }
}