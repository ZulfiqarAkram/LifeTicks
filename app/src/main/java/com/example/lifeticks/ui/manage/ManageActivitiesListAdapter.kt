package com.example.lifeticks.ui.manage

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lifeticks.data.entity.TrackedActivity
import com.example.lifeticks.databinding.ItemManageActivityBinding

class ManageActivitiesListAdapter(
    private val onToggleActive: (Long, Boolean) -> Unit,
    private val onDelete: (TrackedActivity) -> Unit,
    private val onEdit: (TrackedActivity) -> Unit
) : RecyclerView.Adapter<ManageActivitiesListAdapter.ViewHolder>() {

	private var items: List<TrackedActivity> = emptyList()

	fun submitList(list: List<TrackedActivity>) {
		items = list
		notifyDataSetChanged()
	}

	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
		val binding = ItemManageActivityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
		return ViewHolder(binding)
	}

	override fun getItemCount(): Int = items.size

	override fun onBindViewHolder(holder: ViewHolder, position: Int) {
		holder.bind(items[position])
	}

	inner class ViewHolder(private val binding: ItemManageActivityBinding) : RecyclerView.ViewHolder(binding.root) {
		fun bind(item: TrackedActivity) {
			binding.textName.text = item.name
			binding.switchActive.setOnCheckedChangeListener(null)
			binding.switchActive.isChecked = item.isActive
			try { binding.colorPreview.setBackgroundColor(Color.parseColor(item.color)) } catch (_: Throwable) {}
            binding.switchActive.setOnCheckedChangeListener { _, isChecked -> onToggleActive(item.id, isChecked) }
            binding.buttonEdit.setOnClickListener { onEdit(item) }
			binding.buttonDelete.setOnClickListener { onDelete(item) }
		}
	}
}

