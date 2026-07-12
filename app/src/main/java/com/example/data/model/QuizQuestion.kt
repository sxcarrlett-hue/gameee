package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_questions")
data class QuizQuestion(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val kategori: String,
    val pertanyaan: String,
    val pilihan_a: String,
    val pilihan_b: String,
    val pilihan_c: String,
    val pilihan_d: String,
    val pilihan_e: String,
    val jawaban_benar: String // "A", "B", "C", "D", "E"
)
