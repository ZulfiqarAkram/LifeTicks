package com.example.lifeticks.ui.main

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.lifeticks.ui.daily.DailyLogFragment
import com.example.lifeticks.ui.manage.ManageActivitiesFragment
import com.example.lifeticks.ui.stats.StatsFragment
import com.example.lifeticks.ui.about.AboutFragment

class MainPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 4
    override fun createFragment(position: Int): Fragment = when (position) {
        0 -> DailyLogFragment()
        1 -> ManageActivitiesFragment()
        2 -> StatsFragment()
        else -> AboutFragment()
    }
}

