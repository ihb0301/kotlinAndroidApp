package com.example.hw3_012

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentContainerView

interface questionListener{
    fun onSelected()
}

class MainActivity : AppCompatActivity(),questionListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

    }

    override fun onSelected() {
        findViewById<FragmentContainerView>(R.id.nav_host_fragment)
    }
}