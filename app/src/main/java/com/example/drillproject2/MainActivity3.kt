package com.example.drillproject2

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.drillproject2.databinding.ActivityMain3Binding
import com.google.android.material.tabs.TabLayout

class MainActivity3 : AppCompatActivity() {
    private lateinit var bind : ActivityMain3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bind = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(bind.root)

        setFragment(BlankFragment())

        bind.taber.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(p0: TabLayout.Tab?) {
                when (p0?.position) {
                    0 -> setFragment(BlankFragment())
                    1 -> setFragment(BlankFragment2())
                    2 -> setFragment(BlankFragment3())
                }
            }

            override fun onTabUnselected(p0: TabLayout.Tab?) {

            }

            override fun onTabReselected(p0: TabLayout.Tab?) {

            }
        })

    }

    @SuppressLint("CommitTransaction")
    private fun setFragment(frag : Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(bind.rvViewer.id, frag)
            .commit()
    }
}