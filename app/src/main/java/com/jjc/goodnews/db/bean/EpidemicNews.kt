package com.jjc.goodnews.db.bean

import androidx.room.Entity
import androidx.room.PrimaryKey

data class EpidemicNews(var msg :String, var code:Int,var result:NewsResult)

data class NewsResult(var curpage:Int,var allnum:Int, var newslist:List<NewsItem>)

@Entity
data class NewsItem(
    @PrimaryKey var id: String,
    var ctime: String,
    var title: String,
    var description: String,
    var source: String,
    var picUrl: String,
    var url: String
)
