package com.jjc.goodnews.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.jjc.goodnews.db.bean.NewsItem

@Dao
interface NewsItemDao {
    @Query("SELECT * FROM NewsItem")
    suspend fun getAll(): List<NewsItem>

    @Insert
    suspend fun insertAll(newsItem: List<NewsItem>?)

    @Query("DELETE FROM NewsItem")
    suspend fun deleteAll()
}