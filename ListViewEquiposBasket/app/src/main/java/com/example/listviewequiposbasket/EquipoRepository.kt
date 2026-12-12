package com.example.listviewequiposbasket

class EquipoRepository {

    val lista: MutableList<Equipo> = poblarSpinner()

    companion object {
        fun poblarSpinner(): MutableList<Equipo> {
            return mutableListOf(
                Equipo("Maccabi Basketball Club", "Tel Aviv", "Israel", 1932, R.drawable.club2),
                Equipo("Košarkaški Klub Crvena Zvezda", "Belgrado", "Serbia", 1945, R.drawable.club1),
                Equipo("Basketball Club Žalgiris", "Kaunas", "Lituania", 1944, R.drawable.club3),
                Equipo("Club Deportivo Baskonia ", "Vitoria", " España", 1959, R.drawable.club4),
                Equipo("Panathinaikos Basketball Club", "Atenas", "Grecia", 1919, R.drawable.club5)
            )
        }
    }
}