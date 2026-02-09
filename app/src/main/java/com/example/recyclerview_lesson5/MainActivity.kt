package com.example.recyclerview_lesson5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.recyclerview_lesson5.fragments.CoursesFragment
import com.example.recyclerview_lesson5.fragments.ProductsFragment
import com.example.recyclerview_lesson5.fragments.UsersFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bottomNavigationView = findViewById(R.id.bottomNavigationView)

        // Load initial fragment
        if (savedInstanceState == null) {
            loadFragment(ProductsFragment())
        }

        // Set up bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_products -> {
                    loadFragment(ProductsFragment())
                    true
                }
                R.id.navigation_courses -> {
                    loadFragment(CoursesFragment())
                    true
                }
                R.id.navigation_users -> {
                    loadFragment(UsersFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}