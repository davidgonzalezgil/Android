package com.example.b22porttriatlandscape

import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import androidx.fragment.app.commitNow
import com.example.b22porttriatlandscape.Shakespeare.DIALOGUE
import com.example.b22porttriatlandscape.Shakespeare.TITLES

class MainActivity : AppCompatActivity() {

    private var mDualPane = false
    private var mCurrentPosition = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState != null) {
            mCurrentPosition = savedInstanceState.getInt(KEY_CURRENT_POSITION, -1)
        }

        val frameLayout = findViewById<FrameLayout>(R.id.frameLayout)
        val masterFragment: MasterFragment

        if (frameLayout != null) { // Modo Portrait
            mDualPane = false
            var existingMaster = supportFragmentManager.findFragmentByTag("MASTER") as? MasterFragment
            val existingDetail = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail)

            if (existingMaster == null || existingDetail != null) {
                supportFragmentManager.commitNow {
                    if (existingMaster == null) {
                        existingMaster = MasterFragment()
                        add(R.id.frameLayout, existingMaster!!, "MASTER")
                    }
                    if (existingDetail != null) {
                        remove(existingDetail)
                    }
                }
            }
            masterFragment = existingMaster!!
        } else { // Modo Landscape
            mDualPane = true
            if (supportFragmentManager.backStackEntryCount > 0) {
                supportFragmentManager.popBackStackImmediate()
            }

            var existingMaster = supportFragmentManager.findFragmentById(R.id.frameLayoutMaster) as? MasterFragment
            var existingDetail = supportFragmentManager.findFragmentById(R.id.frameLayoutDetail) as? DetailFragment

            if (existingMaster == null || existingDetail == null) {
                supportFragmentManager.commitNow {
                    if (existingMaster == null) {
                        existingMaster = MasterFragment()
                        add(R.id.frameLayoutMaster, existingMaster!!)
                    }
                    if (existingDetail == null) {
                        existingDetail = DetailFragment()
                        add(R.id.frameLayoutDetail, existingDetail!!)
                    }
                }
            }
            masterFragment = existingMaster!!
        }

        masterFragment.setOnMasterSelectedListener(object : MasterFragment.OnMasterSelectedListener {
            override fun onItemSelected(position: Int) {
                mCurrentPosition = position
                if (position in DIALOGUE.indices) {
                    showObraDetails(TITLES[position], DIALOGUE[position])
                } else {
                    showObraDetails("Error", "TITLE NOT FOUND")
                }
            }
        })

        if (mCurrentPosition in DIALOGUE.indices && mDualPane) {
            showObraDetails(TITLES[mCurrentPosition], DIALOGUE[mCurrentPosition])
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CURRENT_POSITION, mCurrentPosition)
    }

    private fun showObraDetails(titulo: String, parrafos: String) {
        if (mDualPane) { // Modo Landscape
            val detailFragment = supportFragmentManager
                .findFragmentById(R.id.frameLayoutDetail) as? DetailFragment
            detailFragment?.showSelectedObra(titulo, parrafos)
        } else { // Modo Portrait
            val detailFragment = DetailFragment.newInstance(titulo, parrafos)
            supportFragmentManager.commit {
                replace(R.id.frameLayout, detailFragment)
                addToBackStack(null)
            }
        }
    }

    companion object {
        private const val KEY_CURRENT_POSITION = "KEY_CURRENT_POSITION"
    }
}