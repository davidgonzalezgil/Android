package com.example.spinnerfutbol

class TeamRepository {

    init {
        populateTeams()
    }

    companion object {
        private var teams: ArrayList<Team>? = null

        private fun populateTeams(): ArrayList<Team> {
            teams = ArrayList()
            teams?.add(Team("Racing Club", "Avellaneda", "Argentina", 1903, R.drawable.image6))
            teams?.add(Team("Club Nacional", "Montevideo", "Uruguay", 1899, R.drawable.image7))
            teams?.add(Team("SE Palmeiras", "Sao Paulo", "Brasil", 1914, R.drawable.image8))
            teams?.add(Team("Atlético Nacional", "Medellin", "Colombia", 1947, R.drawable.image10))
            teams?.add(Team("Club Olimpia", "Asuncion", "Paraguay", 1902, R.drawable.image9))
            return teams!!
        }

        fun getTeams(): ArrayList<Team> {
            return populateTeams()
        }
    }
}