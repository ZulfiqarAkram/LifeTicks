package com.example.lifeticks.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
	tableName = "activity_logs",
	indices = [Index(value = ["date", "activityId"], unique = true)]
)
data class ActivityLog(
	@PrimaryKey(autoGenerate = true) val id: Long = 0,
	val date: String,
	val activityId: Long
)

