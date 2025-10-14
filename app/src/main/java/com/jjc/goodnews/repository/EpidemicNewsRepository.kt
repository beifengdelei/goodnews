package com.jjc.goodnews.repository

import android.util.Log
import com.jjc.goodnews.App
import com.jjc.goodnews.db.bean.EpidemicNews
import com.jjc.goodnews.db.bean.NewsResult
import com.jjc.goodnews.network.NetworkRequest
import com.jjc.goodnews.utils.Constant.CODE
import com.jjc.goodnews.utils.Constant.REQUEST_TIMESTAMP
import com.jjc.goodnews.utils.Constant.SUCCESS
import com.jjc.goodnews.utils.EasyDataStore
import com.jjc.goodnews.utils.EasyDate
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

const val TAG:String = "EpidemicNewsRepository"
@ViewModelScoped
class EpidemicNewsRepository @Inject constructor() : BaseRepository() {

    companion object {
        lateinit var epidemicNews: EpidemicNews
    }

    fun getEpidemicNews() = fire(Dispatchers.IO) {
        if(EasyDate.timestamp <= EasyDataStore.getData(REQUEST_TIMESTAMP,1625107306051L)){
            Log.d(TAG, "getEpidemicNews: 从数据库中获取")
            epidemicNews = getLocalForNews()
        }else{
            Log.d(TAG, "getEpidemicNews: 从网络中获取")
            epidemicNews = NetworkRequest.getEpidemicNews()
            saveNews(epidemicNews)
        }
        if (epidemicNews.code == CODE) Result.success(epidemicNews)
        else Result.failure(RuntimeException("getNews response code is ${epidemicNews.code} msg is ${epidemicNews.msg}"))
    }

    /**
     * 保存到本地数据库
     */
    private suspend fun saveNews(epidemicNews: EpidemicNews) {
        Log.d(TAG, "saveNews: 保存到本地数据库")
        EasyDataStore.putData(REQUEST_TIMESTAMP, EasyDate.getMillisNextEarlyMorning())
        App.database.newsItemDao().deleteAll()
        App.database.newsItemDao().insertAll(epidemicNews.result.newslist)
    }

    /**
     * 从本地数据库中加载
     */
    private suspend fun getLocalForNews() = EpidemicNews(SUCCESS, CODE, NewsResult(1,1,App.database.newsItemDao().getAll()))

}