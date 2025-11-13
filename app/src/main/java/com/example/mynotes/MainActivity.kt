package com.example.mynotes

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle    import androidx.fragment.app.Fragment
import com.example.mynotes.fragments.AboutFragment
import com.example.mynotes.fragments.HomeFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private val homeFragment = HomeFragment()
    private val aboutFragment = AboutFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigationView: BottomNavigationView = findViewById(R.id.bottom_navigation_view)
        replaceFragment(homeFragment) // Default: HomeFragment

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> { replaceFragment(homeFragment); true }
                R.id.navigation_about -> { replaceFragment(aboutFragment); true }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container, fragment)
            commit()
        }
    }
}
    