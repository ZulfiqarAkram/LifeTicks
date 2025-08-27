package com.example.lifeticks.ui.stats.list

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lifeticks.data.dao.ActivityCount
import com.example.lifeticks.databinding.ItemStatActivityBinding

class StatsAdapter : RecyclerView.Adapter<StatsAdapter.ViewHolder>() {

    private var items: List<ActivityCount> = emptyList()

    fun submit(list: List<ActivityCount>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStatActivityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    class ViewHolder(private val binding: ItemStatActivityBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ActivityCount) {
            binding.textName.text = item.name
            binding.textCount.text = item.count.toString()
            try { binding.colorBadge.setBackgroundColor(Color.parseColor(item.color)) } catch (_: Throwable) {}
        }
    }
}

