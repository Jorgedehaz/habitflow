package edu.cas.habitflow.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.cas.habitflow.data.local.dao.HabitDao
import edu.cas.habitflow.data.local.entity.HabitEntity

@Database(
    entities = [HabitEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun habitDao(): HabitDao
}
