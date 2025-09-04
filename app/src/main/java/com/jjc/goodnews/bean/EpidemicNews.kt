package com.jjc.goodnews.bean

data class EpidemicNews(val code:Int,val msg :String,val result:NewsList)

data class NewsList(val list:List<NewsItem>)

data class NewsItem(val mtime:String,val title:String,val digest:String)
