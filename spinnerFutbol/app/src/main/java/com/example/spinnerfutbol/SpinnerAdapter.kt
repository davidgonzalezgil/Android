package com.example.spinnerfutbol

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class SpinnerAdapter(context: Context, private val list: ArrayList<Team>) : ArrayAdapter<Team>(context, 0, list) {

    // metodos que crea cada vista del spinner
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createItemView(position, convertView, parent)
    }

    // metodo para descolgar el dropdown del spinner
    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createItemView(position, convertView, parent)
    }

    private fun createItemView(position: Int, convertView: View?, parent: ViewGroup): View {
        var view = convertView
        if (view == null) {
            view = View.inflate(context, R.layout.elemento, null)
        }

        val team = list[position]

        val name = view.findViewById<TextView>(R.id.name)
        name.text = team.name
        val year = view.findViewById<TextView>(R.id.year)
        year.text = team.year.toString()
        val country = view.findViewById<TextView>(R.id.country)
        country.text = team.country
        val city = view.findViewById<TextView>(R.id.city)
        city.text = team.city
        val crest = view.findViewById<ImageView>(R.id.escudo)
        crest.setImageResource(team.crest)

        return view
    }
}