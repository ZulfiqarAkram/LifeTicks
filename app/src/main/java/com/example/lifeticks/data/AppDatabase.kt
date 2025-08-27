package com.example.lifeticks.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.lifeticks.data.dao.ActivityDao
import com.example.lifeticks.data.dao.ActivityLogDao
import com.example.lifeticks.data.entity.ActivityLog
import com.example.lifeticks.data.entity.TrackedActivity

@Database(
	entities = [TrackedActivity::class, ActivityLog::class],
	version = 1,
	exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
	abstract fun activityDao(): ActivityDao
	abstract fun activityLogDao(): ActivityLogDao

	companion object {
		@Volatile private var INSTANCE: AppDatabase? = null

		fun getInstance(context: Context): AppDatabase {
			return INSTANCE ?: synchronized(this) {
				Room.databaseBuilder(
					context.applicationContext,
					AppDatabase::class.java,
					"lifeticks.db"
				).build().also { INSTANCE = it }
			}
		}
	}
}

