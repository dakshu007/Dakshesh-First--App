package com.dakshesh.portfolio

import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.dakshesh.portfolio.databinding.ActivityMainBinding
import com.dakshesh.portfolio.ui.home.HomeFragment
import com.dakshesh.portfolio.ui.projects.ProjectsFragment
import com.dakshesh.portfolio.ui.skills.SkillsFragment
import com.dakshesh.portfolio.ui.work.WorkFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: SharedPreferences
    private var isDarkMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("dakshesh_prefs", MODE_PRIVATE)
        isDarkMode = prefs.getBoolean("dark_mode", false)
        applyTheme(isDarkMode)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        updateThemeIcon()
        setupBottomNavigation()
        setupThemeToggle()

        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_work -> {
                    loadFragment(WorkFragment())
                    true
                }
                R.id.nav_projects -> {
                    loadFragment(ProjectsFragment())
                    true
                }
                R.id.nav_skills -> {
                    loadFragment(SkillsFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun setupThemeToggle() {
        binding.btnThemeToggle.setOnClickListener {
            isDarkMode = !isDarkMode
            prefs.edit().putBoolean("dark_mode", isDarkMode).apply()
            applyTheme(isDarkMode)
            updateThemeIcon()
        }
    }

    private fun applyTheme(darkMode: Boolean) {
        if (darkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }

    private fun updateThemeIcon() {
        if (isDarkMode) {
            binding.btnThemeToggle.setImageResource(R.drawable.ic_sun)
        } else {
            binding.btnThemeToggle.setImageResource(R.drawable.ic_moon)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                R.anim.fragment_enter,
                R.anim.fragment_exit
            )
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
