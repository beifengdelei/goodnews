package com.jjc.goodnews.network

import com.jjc.goodnews.db.bean.EpidemicNews
import com.jjc.goodnews.utils.Constant.API_KEY
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    /**
     * 获取新闻数据
     */
    @GET("/generalnews/index?key=$API_KEY")
    fun getNewsList(): Call<EpidemicNews>
}