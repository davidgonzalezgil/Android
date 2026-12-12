package com.example.b22porttriatlandscape

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ScrollView
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailFragment : Fragment() {

    private var textViewTitle: TextView? = null
    private var textViewParagraphs: TextView? = null
    private var scrollViewParagraphs: ScrollView? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        textViewTitle = view.findViewById(R.id.textViewObraTitle)
        textViewParagraphs = view.findViewById(R.id.textViewCountryName)
        scrollViewParagraphs = view.findViewById(R.id.scrollViewParagraphs)

        arguments?.let { bundle ->
            if (bundle.containsKey(KEY_OBRA_PARAGRAPHS)) {
                showSelectedObra(
                    bundle.getString(KEY_OBRA_TITLE, ""),
                    bundle.getString(KEY_OBRA_PARAGRAPHS, "")
                )
            }
        }
    }

    fun showSelectedObra(title: String, paragraphs: String) {
        textViewTitle?.text = title
        textViewParagraphs?.text = paragraphs
        scrollViewParagraphs?.scrollTo(0, 0)
    }

    companion object {
        const val KEY_OBRA_TITLE = "KEY_OBRA_TITLE"
        const val KEY_OBRA_PARAGRAPHS = "KEY_OBRA_PARAGRAPHS"

        fun newInstance(title: String, paragraphs: String): DetailFragment {
            return DetailFragment().apply {
                arguments = Bundle().apply {
                    putString(KEY_OBRA_TITLE, title)
                    putString(KEY_OBRA_PARAGRAPHS, paragraphs)
                }
            }
        }
    }
}