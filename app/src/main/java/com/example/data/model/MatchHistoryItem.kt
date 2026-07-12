package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "match_history")
data class MatchHistoryItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val namaLawan: String,
    val kategori: String,
    val skorPemain: Int,
    val skorLawan: Int,
    val waktuPemain: Long, // in seconds
    val waktuLawan: Long, // in seconds
    val hasil: String, // "Menang", "Kalah", "Seri"
    val tanggal: Long // timestamp
)
