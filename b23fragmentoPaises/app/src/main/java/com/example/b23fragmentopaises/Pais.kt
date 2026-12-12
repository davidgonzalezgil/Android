package com.example.b23fragmentopaises

import java.io.Serializable

// clase modelo para guardar los datos de cada pais
data class Pais(
    val nombre: String,
    val poblacion: String,
    val superficie: String,
    val capital: String,
    val banderaResId: Int
) : Serializable

// objeto con la lista fija de paises del ejercicio
object DatosPaises {
    val lista = listOf(
        Pais("Austria", "8,932,664", "83,855 km²", "Viena", R.drawable.bandera_austria),
        Pais("Bélgica", "11,566,041", "30,528 km²", "Bruselas", R.drawable.bandera_belgica),
        Pais("Bulgaria", "6,916,548", "110,994 km²", "Sofía", R.drawable.bandera_bulgaria),
        Pais("Croacia", "4,036,355", "56,594 km²", "Zagreb", R.drawable.bandera_croacia),
        Pais("Chequia", "10,701,777", "78,866 km²", "Praga", R.drawable.bandera_chequia),
        Pais("Dinamarca", "5,840,045", "43,075 km²", "Copenhague", R.drawable.bandera_dinamarca),
        Pais("Estonia", "1,330,068", "45,227 km²", "Tallin", R.drawable.bandera_estonia),
        Pais("Finland", "5,533,793", "338,424 km²", "Helsinki", R.drawable.bandera_finlandia),
        Pais("Francia", "67,439,599", "640,679 km²", "París", R.drawable.bandera_francia),
        Pais("Germany", "83,155,031", "357,021 km²", "Berlín", R.drawable.bandera_alemania)
    )
}