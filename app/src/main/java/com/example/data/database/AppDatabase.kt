package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.ActivityLogItem
import com.example.data.model.MatchHistoryItem
import com.example.data.model.QuizQuestion

@Database(
    entities = [QuizQuestion::class, MatchHistoryItem::class, ActivityLogItem::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun quizDao(): QuizDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "quiz_battle_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
