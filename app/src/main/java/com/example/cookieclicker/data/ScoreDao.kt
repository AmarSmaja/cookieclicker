package com.example.cookieclicker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ScoreDao {
    @Insert
    fun insertScore(score: Score)

    @Query("SELECT * FROM scores ORDER BY score DESC")
    fun getAllScores(): List<Score>
}