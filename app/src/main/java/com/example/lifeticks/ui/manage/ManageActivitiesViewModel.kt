package com.example.lifeticks.ui.manage

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.lifeticks.data.entity.TrackedActivity
import com.example.lifeticks.data.repo.ActivityRepository
import kotlinx.coroutines.launch

class ManageActivitiesViewModel(application: Application) : AndroidViewModel(application) {
	private val repo = ActivityRepository.getInstance(application)
	val uiState: LiveData<List<TrackedActivity>> = repo.observeAllActivities()

	fun create(name: String, color: String) {
		viewModelScope.launch { repo.upsertActivity(TrackedActivity(name = name, color = color, isActive = true)) }
	}

	fun update(id: Long, name: String, color: String) {
		viewModelScope.launch { repo.updateActivity(TrackedActivity(id = id, name = name, color = color, isActive = uiState.value?.firstOrNull { it.id == id }?.isActive ?: true)) }
	}

	fun setActive(id: Long, active: Boolean) {
		viewModelScope.launch { repo.setActivityActive(id, active) }
	}

	fun delete(item: TrackedActivity) {
		viewModelScope.launch { repo.deleteActivity(item) }
	}
}

