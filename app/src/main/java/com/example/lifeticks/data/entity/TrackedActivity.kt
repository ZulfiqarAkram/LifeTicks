package com.example.lifeticks.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activities")
data class TrackedActivity(
	@PrimaryKey(autoGenerate = true) val id: Long = 0,
	val name: String,
	val color: String,
	val isActive: Boolean = true
)

