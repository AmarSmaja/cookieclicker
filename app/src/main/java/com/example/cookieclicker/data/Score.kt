package com.example.cookieclicker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scores")
data class Score(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val score: Long,
    val createdAt: Long = System.currentTimeMillis()
)