package com.example.lifeticks.ui.daily

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.viewModelScope
import com.example.lifeticks.data.entity.ActivityLog
import com.example.lifeticks.data.entity.TrackedActivity
import com.example.lifeticks.data.repo.ActivityRepository
import com.example.lifeticks.ui.common.DateUtils
import kotlinx.coroutines.launch
import java.time.LocalDate

class DailyLogViewModel(application: Application) : AndroidViewModel(application) {
	private val repo = ActivityRepository.getInstance(application)

	private var currentDate: LocalDate = DateUtils.today()
	private val activitiesLiveData: LiveData<List<TrackedActivity>> = repo.observeActiveActivities()
	private var logsLiveData: LiveData<List<ActivityLog>> = repo.observeLogsByDate(DateUtils.toKey(currentDate))

	val uiState = MediatorLiveData<DailyLogUiState>().apply {
		addSource(activitiesLiveData) { rebuildState() }
		addSource(logsLiveData) { rebuildState() }
	}

	private fun rebuildState() {
		val activities = activitiesLiveData.value.orEmpty()
		val logs = logsLiveData.value.orEmpty()
		val selectedIds = logs.map { it.activityId }.toSet()
		uiState.value = DailyLogUiState(
			date = currentDate,
			activities = activities,
			selectedActivityIds = selectedIds
		)
	}

	fun goToPreviousDay() { changeDay(-1) }
	fun goToNextDay() { changeDay(1) }

	fun setDate(date: LocalDate) {
		currentDate = date
		uiState.removeSource(logsLiveData)
		logsLiveData = repo.observeLogsByDate(DateUtils.toKey(currentDate))
		uiState.addSource(logsLiveData) { rebuildState() }
		rebuildState()
	}

	private fun changeDay(delta: Long) {
        currentDate = currentDate.plusDays(delta)
        uiState.removeSource(logsLiveData)
        logsLiveData = repo.observeLogsByDate(DateUtils.toKey(currentDate))
        uiState.addSource(logsLiveData) { rebuildState() }
        rebuildState()
	}

	fun toggleActivity(activityId: Long) {
        // Optimistic UI update for instant visual feedback
        uiState.value?.let { current ->
            val newSelected = current.selectedActivityIds.toMutableSet().apply {
                if (contains(activityId)) remove(activityId) else add(activityId)
            }
            uiState.value = current.copy(selectedActivityIds = newSelected)
        }
        viewModelScope.launch { repo.toggleLog(DateUtils.toKey(currentDate), activityId) }
	}
}

data class DailyLogUiState(
	val date: LocalDate,
	val activities: List<TrackedActivity>,
	val selectedActivityIds: Set<Long>
)

