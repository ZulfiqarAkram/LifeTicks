package com.example.lifeticks.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.lifeticks.data.entity.TrackedActivity

@Dao
interface ActivityDao {
	@Query("SELECT * FROM activities ORDER BY name ASC")
	fun observeAll(): LiveData<List<TrackedActivity>>

	@Query("SELECT * FROM activities WHERE isActive = 1 ORDER BY name ASC")
	fun observeActive(): LiveData<List<TrackedActivity>>

	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insert(activity: TrackedActivity): Long

	@Update
	suspend fun update(activity: TrackedActivity)

	@Delete
	suspend fun delete(activity: TrackedActivity)

	@Query("UPDATE activities SET isActive = :active WHERE id = :id")
	suspend fun setActive(id: Long, active: Boolean)
}

