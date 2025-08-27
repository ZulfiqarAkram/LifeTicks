package com.example.lifeticks.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.lifeticks.data.entity.ActivityLog

@Dao
interface ActivityLogDao {
	@Query("SELECT * FROM activity_logs WHERE date = :date")
	fun observeByDate(date: String): LiveData<List<ActivityLog>>

	@Insert(onConflict = OnConflictStrategy.IGNORE)
	suspend fun insert(log: ActivityLog): Long

	@Query("DELETE FROM activity_logs WHERE date = :date AND activityId = :activityId")
	suspend fun deleteByDateAndActivity(date: String, activityId: Long)

	@Query("SELECT COUNT(*) FROM activity_logs WHERE date = :date AND activityId = :activityId")
	suspend fun exists(date: String, activityId: Long): Int

	@Query("SELECT al.date AS date, COUNT(*) AS count FROM activity_logs al WHERE al.date BETWEEN :start AND :end GROUP BY al.date ORDER BY al.date")
	fun observeCountsByDate(start: String, end: String): LiveData<List<DateCount>>

    @Query(
        "SELECT a.id AS activityId, a.name AS name, a.color AS color, COUNT(al.id) AS count " +
        "FROM activities a LEFT JOIN activity_logs al ON a.id = al.activityId AND al.date BETWEEN :start AND :end " +
        "GROUP BY a.id, a.name, a.color ORDER BY count DESC"
    )
	fun observeActivityCounts(start: String, end: String): LiveData<List<ActivityCount>>
}

data class DateCount(
	val date: String,
	val count: Int
)

data class ActivityCount(
	val activityId: Long,
	val name: String,
	val color: String,
	val count: Int
)

