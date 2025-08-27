package com.example.lifeticks.data.repo

import android.content.Context
import androidx.lifecycle.LiveData
import com.example.lifeticks.data.AppDatabase
import com.example.lifeticks.data.entity.ActivityLog
import com.example.lifeticks.data.entity.TrackedActivity

class ActivityRepository private constructor(context: Context) {
	private val db = AppDatabase.getInstance(context)
	private val activityDao = db.activityDao()
	private val logDao = db.activityLogDao()

	fun observeActiveActivities(): LiveData<List<TrackedActivity>> = activityDao.observeActive()
	fun observeAllActivities(): LiveData<List<TrackedActivity>> = activityDao.observeAll()
	fun observeLogsByDate(date: String) = logDao.observeByDate(date)
	fun observeCountsByDate(start: String, end: String) = logDao.observeCountsByDate(start, end)
	fun observeActivityCounts(start: String, end: String) = logDao.observeActivityCounts(start, end)

	suspend fun upsertActivity(activity: TrackedActivity): Long =
		kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { activityDao.insert(activity) }

	suspend fun updateActivity(activity: TrackedActivity) =
		kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { activityDao.update(activity) }

	suspend fun deleteActivity(activity: TrackedActivity) =
		kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { activityDao.delete(activity) }

	suspend fun setActivityActive(id: Long, active: Boolean) =
		kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) { activityDao.setActive(id, active) }

	suspend fun toggleLog(date: String, activityId: Long) =
		kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
			val exists = logDao.exists(date, activityId) > 0
			if (exists) {
				logDao.deleteByDateAndActivity(date, activityId)
			} else {
				logDao.insert(ActivityLog(date = date, activityId = activityId))
			}
		}

	companion object {
		@Volatile private var INSTANCE: ActivityRepository? = null
		fun getInstance(context: Context): ActivityRepository {
			return INSTANCE ?: synchronized(this) {
				ActivityRepository(context.applicationContext).also { INSTANCE = it }
			}
		}
	}
}

