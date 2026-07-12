package com.example.data.repository

import com.example.data.database.DatabaseSeeder
import com.example.data.database.QuizDao
import com.example.data.model.ActivityLogItem
import com.example.data.model.MatchHistoryItem
import com.example.data.model.QuizQuestion
import kotlinx.coroutines.flow.Flow

class QuizRepository(private val quizDao: QuizDao) {

    val allMatches: Flow<List<MatchHistoryItem>> = quizDao.getAllMatches()
    val allLogs: Flow<List<ActivityLogItem>> = quizDao.getAllLogs()

    suspend fun checkAndSeedDatabase() {
        val count = quizDao.getQuestionsCount()
        if (count == 0) {
            val questions = DatabaseSeeder.getQuestions()
            quizDao.insertQuestions(questions)
            insertLog("Inisialisasi Database", "Berhasil memasukkan ${questions.size} soal kuis ke database.")
        }
    }

    suspend fun getRandomQuestions(category: String): List<QuizQuestion> {
        return quizDao.getRandomQuestionsByCategory(category)
    }

    suspend fun insertMatch(match: MatchHistoryItem) {
        quizDao.insertMatch(match)
    }

    suspend fun clearHistory() {
        quizDao.clearMatchHistory()
        insertLog("Bersihkan Riwayat", "Seluruh riwayat pertandingan telah dihapus.")
    }

    suspend fun insertLog(aktivitas: String, detail: String) {
        val log = ActivityLogItem(
            timestamp = System.currentTimeMillis(),
            aktivitas = aktivitas,
            detail = detail
        )
        quizDao.insertLog(log)
    }

    suspend fun clearLogs() {
        quizDao.clearLogs()
    }
}
