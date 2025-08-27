package com.example.lifeticks.ui.stats

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import com.example.lifeticks.data.dao.ActivityCount
import com.example.lifeticks.data.repo.ActivityRepository
import com.example.lifeticks.ui.common.DateUtils
import java.time.LocalDate

enum class Range { DAY, WEEK, MONTH, YEAR }

class StatsViewModel(application: Application) : AndroidViewModel(application) {
	private val repo = ActivityRepository.getInstance(application)
	private var selectedRange: Range = Range.MONTH
	private var anchorDate: LocalDate = DateUtils.today()

    private var activityCounts: LiveData<List<ActivityCount>> = rangeToLiveData()
    val uiState = MediatorLiveData<StatsUiState>().apply {
        addSource(activityCounts) { rebuild() }
    }

    fun setRange(range: Range) {
        if (range == selectedRange) return
        selectedRange = range
        uiState.removeSource(activityCounts)
        activityCounts = rangeToLiveData()
        uiState.addSource(activityCounts) { rebuild() }
        rebuild()
    }

	private fun rangeToLiveData(): LiveData<List<ActivityCount>> {
		val (start, end) = when (selectedRange) {
			Range.DAY -> Pair(anchorDate, anchorDate)
			Range.WEEK -> Pair(DateUtils.startOfWeek(anchorDate), DateUtils.endOfWeek(anchorDate))
			Range.MONTH -> Pair(DateUtils.startOfMonth(anchorDate), DateUtils.endOfMonth(anchorDate))
			Range.YEAR -> Pair(DateUtils.startOfYear(anchorDate), DateUtils.endOfYear(anchorDate))
		}
		return repo.observeActivityCounts(DateUtils.toKey(start), DateUtils.toKey(end))
	}

	private fun rebuild() {
		val counts = activityCounts.value.orEmpty()
		val total = counts.sumOf { it.count }
		uiState.value = StatsUiState(counts, total)
	}
}

data class StatsUiState(
	val counts: List<ActivityCount>,
	val total: Int
)

