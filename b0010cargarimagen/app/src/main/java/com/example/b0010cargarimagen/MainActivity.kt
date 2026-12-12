package com.example.b0010cargarimagen

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var btnAbrirImagen = findViewById<Button>(R.id.btnCalcular)
        var imageView = findViewById<ImageView>(R.id.imgView)

        btnAbrirImagen.setOnClickListener {
            imageView.setImageResource(R.drawable.avatar_1)
        }
    }
}