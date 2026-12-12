package com.example.b22porttriatlandscape

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.ListFragment

class MasterFragment : ListFragment() {

    private var mOnMasterSelectedListener: OnMasterSelectedListener? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val obrasAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_activated_1,
            Shakespeare.TITLES
        )
        listAdapter = obrasAdapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE
        listView.setOnItemClickListener { _, _, position, _ ->
            listView.setItemChecked(position, true)
            mOnMasterSelectedListener?.onItemSelected(position)
        }
    }

    fun setOnMasterSelectedListener(listener: OnMasterSelectedListener?) {
        mOnMasterSelectedListener = listener
    }

    interface OnMasterSelectedListener {
        fun onItemSelected(position: Int)
    }
}