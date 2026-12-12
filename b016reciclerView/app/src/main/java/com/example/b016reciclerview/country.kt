package com.example.b016reciclerview

class country {

    private var countryList: MutableList<CountryItem> = mutableListOf()

    fun countryRepo() {
        countryList = mutableListOf(
            CountryItem("Brasil", "🇧🇷"),
            CountryItem("España", "🇪🇸"),
            CountryItem("Argentina", "🇦🇷"),
            CountryItem("México", "🇲🇽"),
            CountryItem("Colombia", "🇨🇴"),
            CountryItem("Chile", "🇨🇱"),
            CountryItem("Perú", "🇵🇪"),
            CountryItem("Uruguay", "🇺🇾"),
            CountryItem("Francia", "🇫🇷"),
            CountryItem("Alemania", "🇩🇪"),
            CountryItem("Italia", "🇮🇹"),
            CountryItem("Japón", "🇯🇵"),
            CountryItem("Estados Unidos", "🇺🇸")
        )
    }

    fun getCountryList(): MutableList<CountryItem> {
        return countryList
    }

    fun addCountry(country: CountryItem) {
        countryList.add(country)
    }

    fun removeCountryByIndex(position: Int) {
        if (position in countryList.indices) {
            countryList.removeAt(position)
        }
    }

    //obtener bandera
    fun obtenerBandera(nombrePais: String): String {
        val banderas = mapOf(
            "argentina" to "🇦🇷",
            "australia" to "🇦🇺",
            "brasil" to "🇧🇷", "brazil" to "🇧🇷",
            "canadá" to "🇨🇦", "canada" to "🇨🇦",
            "chile" to "🇨🇱",
            "colombia" to "🇨🇴",
            "egipto" to "🇪🇬", "egypt" to "🇪🇬",
            "españa" to "🇪🇸", "spain" to "🇪🇸",
            "francia" to "🇫🇷", "france" to "🇫🇷",
            "alemania" to "🇩🇪", "germany" to "🇩🇪",
            "india" to "🇮🇳",
            "italia" to "🇮🇹", "italy" to "🇮🇹",
            "japón" to "🇯🇵", "japon" to "🇯🇵", "japan" to "🇯🇵",
            "méxico" to "🇲🇽", "mexico" to "🇲🇽",
            "perú" to "🇵🇪", "peru" to "🇵🇪",
            "sudáfrica" to "🇿🇦", "south africa" to "🇿🇦",
            "corea del sur" to "🇰🇷", "south korea" to "🇰🇷",
            "estados unidos" to "🇺🇸", "eeuu" to "🇺🇸", "usa" to "🇺🇸",
            "uruguay" to "🇺🇾",
            "venezuela" to "🇻🇪",
            "ecuador" to "🇪🇨",
            "bolivia" to "🇧🇴",
            "paraguay" to "🇵🇾",
            "portugal" to "🇵🇹",
            "reino unido" to "🇬🇧", "uk" to "🇬🇧"
        )
        return banderas[nombrePais.trim().lowercase()] ?: "🏳️"
    }
}