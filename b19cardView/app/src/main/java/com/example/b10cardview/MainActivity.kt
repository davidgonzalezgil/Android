package com.example.b10cardview

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.b10cardview.DataRepository

class MainActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: AnimeAdapter
    private lateinit var lManager: RecyclerView.LayoutManager
    private lateinit var repositorio: DataRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        recycler = findViewById(R.id.recyclerView)
        recycler.setHasFixedSize(true)

        lManager = LinearLayoutManager(this)
        recycler.layoutManager = lManager

        val tvSeleccionado = findViewById<TextView>(R.id.tvSeleccionado)

        repositorio = DataRepository()
        val listaAnimes = repositorio.obtenerListaAnimes()

        adapter = AnimeAdapter(
            items = listaAnimes,
            onItemClick = { anime ->
                tvSeleccionado.text = anime.nombre
            },
            onItemLongClick = { position ->
                val animeBorrado = listaAnimes.removeAt(position)
                adapter.notifyItemRemoved(position)
                Toast.makeText(this, "${animeBorrado.nombre} eliminado", Toast.LENGTH_SHORT).show()
            }
        )
        recycler.adapter = adapter

        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        btnAgregar.setOnClickListener {
            listaAnimes.add(Anime(R.drawable.luffy, "One Piece", 999))
            adapter.notifyItemInserted(listaAnimes.size - 1)
            recycler.scrollToPosition(listaAnimes.size - 1)
        }
    }
}