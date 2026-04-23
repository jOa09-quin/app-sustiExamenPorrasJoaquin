package com.example.appporrasjoaquin.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.appporrasjoaquin.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val navView = findViewById<BottomNavigationView>(R.id.bottomNavigation)


        reemplazarFragmento(MisMascotasFragment())

        navView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_mascotas -> reemplazarFragmento(MisMascotasFragment())
                R.id.nav_api -> reemplazarFragmento(ApiFragment())
            }
            true
        }
    }

    private fun reemplazarFragmento(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id. fcvContenedor, fragment)
            .commit()
    }
}