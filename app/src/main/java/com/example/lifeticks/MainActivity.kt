package com.example.lifeticks

import android.os.Bundle
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayoutMediator
import com.example.lifeticks.ui.main.MainPagerAdapter
import android.view.Menu
import android.view.MenuItem
import com.example.lifeticks.databinding.ActivityMainBinding
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val pager = binding.root.findViewById<ViewPager2>(R.id.view_pager)
        val tabs = binding.root.findViewById<TabLayout>(R.id.tab_layout)
        pager.adapter = MainPagerAdapter(this)
        TabLayoutMediator(tabs, pager) { tab, position ->
            tab.text = when (position) {
                0 -> "Main"
                1 -> "Activities"
                2 -> "Stats"
                else -> "About"
            }
        }.attach()

        binding.fab.setOnClickListener {
            // Switch to Activities tab and show add dialog
            pager.currentItem = 1
            // Delay a tick to ensure fragment is attached
            binding.fab.post {
                val fm = supportFragmentManager
                val fragments = fm.fragments
                // Best-effort: show dialog from the current fragment if it is ManageActivitiesFragment
                (fragments.firstOrNull { it.isVisible } as? com.example.lifeticks.ui.manage.ManageActivitiesFragment)
                    ?.childFragmentManager
                    ?.let { com.example.lifeticks.ui.manage.AddEditActivityDialog().show(it, "add_activity") }
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean = false

    override fun onOptionsItemSelected(item: MenuItem): Boolean = false

    override fun onSupportNavigateUp(): Boolean = false
}