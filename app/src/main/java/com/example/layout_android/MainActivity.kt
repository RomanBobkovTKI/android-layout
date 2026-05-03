package com.example.layout_android

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.core.view.WindowCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        // стартовый экран
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, HomeFragment())
            .commit()

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.tab_dp -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.container, DpFragment())
                        .commit()
                    true
                }

                R.id.tab_text -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.container, textFragment())
                        .commit()
                    true
                }

                R.id.tab_background_color -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.container, BackGroundFragment())
                        .commit()
                    true
                }

                R.id.tab_input -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.container, InputFragment())
                        .commit()
                    true
                }

                else -> false
            }
        }
    }
}