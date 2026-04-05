package com.uri.phishguard

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Upar ki title bar ko hide karne ke liye
        supportActionBar?.hide()

        // Bottom Navigation Bar ko dhoondha
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // App start hone par default HomeFragment load hoga
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        // Jab user niche tabs par click karega, tab yeh block chalega
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_contact -> {
                    loadFragment(ContactFragment()) // Contact page yahan connect ho gaya
                    true
                }
                R.id.nav_settings -> {
                    loadFragment(SettingsFragment()) // Settings page yahan connect ho gaya
                    true
                }
                else -> false
            }
        }
    }

    // Yeh function selected fragment ko screen par dikhayega
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}