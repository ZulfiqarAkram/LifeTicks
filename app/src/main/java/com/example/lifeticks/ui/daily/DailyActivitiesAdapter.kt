package com.example.lifeticks.ui.daily

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import com.google.android.material.card.MaterialCardView
import androidx.recyclerview.widget.RecyclerView
import com.example.lifeticks.databinding.ItemActivityBoxBinding
import com.example.lifeticks.data.entity.TrackedActivity

class DailyActivitiesAdapter(
	private val onToggle: (Long) -> Unit
) : RecyclerView.Adapter<DailyActivitiesAdapter.ActivityViewHolder>() {

	private var state: DailyLogUiState = DailyLogUiState(
		date = java.time.LocalDate.now(),
		activities = emptyList(),
		selectedActivityIds = emptySet()
	)

	fun submit(newState: DailyLogUiState) {
		state = newState
		notifyDataSetChanged()
	}

	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActivityViewHolder {
		val binding = ItemActivityBoxBinding.inflate(LayoutInflater.from(parent.context), parent, false)
		return ActivityViewHolder(binding)
	}

	override fun getItemCount(): Int = state.activities.size

	override fun onBindViewHolder(holder: ActivityViewHolder, position: Int) {
		holder.bind(state.activities[position], state.selectedActivityIds.contains(state.activities[position].id))
	}

	inner class ActivityViewHolder(private val binding: ItemActivityBoxBinding) : RecyclerView.ViewHolder(binding.root) {
		fun bind(activity: TrackedActivity, selected: Boolean) {
			binding.textName.text = activity.name
			try {
				binding.card.setCardBackgroundColor(Color.parseColor(activity.color))
			} catch (_: Throwable) {}
			val card = binding.card as MaterialCardView
			card.strokeWidth = if (selected) 8 else 2
			card.strokeColor = if (selected) android.graphics.Color.WHITE else 0x55FFFFFF
			binding.iconCheck.visibility = if (selected) android.view.View.VISIBLE else android.view.View.GONE
			binding.root.setOnClickListener { onToggle(activity.id) }
		}
	}
}

