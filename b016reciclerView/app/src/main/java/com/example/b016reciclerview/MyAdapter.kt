package com.example.b016reciclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyAdapter(
    private val countryList: MutableList<CountryItem>,
    private val countryRepo: country
) : RecyclerView.Adapter<MyAdapter.MiViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MiViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.elemento, parent, false)
        return MiViewHolder(view)
    }

    override fun onBindViewHolder(holder: MiViewHolder, position: Int) {
        val country = countryList[position]
        holder.textViewName.text = country.name
        holder.textViewFlag.text = country.flagEmoji

        holder.itemView.setOnClickListener {
            val currentPosition = holder.bindingAdapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                removeCountry(currentPosition)
            }
        }
    }

    override fun getItemCount(): Int = countryList.size

    fun removeCountry(position: Int) {
        if (position in countryList.indices) {
            countryRepo.removeCountryByIndex(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, countryList.size - position)
        }
    }

    fun addCountry(country: CountryItem) {
        countryRepo.addCountry(country)
        notifyItemInserted(countryList.size - 1)
    }

    class MiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewName: TextView = itemView.findViewById(R.id.textView)
        val textViewFlag: TextView = itemView.findViewById(R.id.tvFlag)
    }
}