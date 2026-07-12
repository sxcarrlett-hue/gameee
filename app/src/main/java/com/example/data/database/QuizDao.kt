package com.example.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.ActivityLogItem
import com.example.data.model.MatchHistoryItem
import com.example.data.model.QuizQuestion
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizDao {
    // Questions
    @Query("SELECT * FROM quiz_questions WHERE kategori = :category ORDER BY RANDOM() LIMIT 30")
    suspend fun getRandomQuestionsByCategory(category: String): List<QuizQuestion>

    @Query("SELECT COUNT(*) FROM quiz_questions")
    suspend fun getQuestionsCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuizQuestion>)

    // Match History
    @Query("SELECT * FROM match_history ORDER BY tanggal DESC")
    fun getAllMatches(): Flow<List<MatchHistoryItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMatch(match: MatchHistoryItem)

    @Query("DELETE FROM match_history")
    suspend fun clearMatchHistory()

    // Activity Logs
    @Query("SELECT * FROM activity_logs ORDER BY timestamp DESC LIMIT 100")
    fun getAllLogs(): Flow<List<ActivityLogItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: ActivityLogItem)

    @Query("DELETE FROM activity_logs")
    suspend fun clearLogs()
}
