package com.jjc.goodnews

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import dagger.hilt.android.AndroidEntryPoint
import com.jjc.goodnews.viewmodel.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jjc.goodnews.db.bean.NewsItem
import com.jjc.goodnews.ui.theme.GoodNewsTheme
import com.jjc.goodnews.utils.showToast

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GoodNewsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                ) {
                    initData()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(news:List<NewsItem>) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                        Text(
                            text = stringResource(R.string.app_name),
                            textAlign = TextAlign.Center,
                            color = Color.Blue
                        )
                },
                navigationIcon = {
                    IconButton(onClick = { "Person".showToast() }) {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = "Person",
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { "Settings".showToast() }) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Settings",
                        )
                    }
                }
            )
        }

    ) {innerPadding ->
        BodyContent(news,Modifier.padding(innerPadding))
    }
}

@Composable
fun initData(viewModel: MainViewModel = viewModel()) {
    val dataState = viewModel.result.observeAsState()
    dataState.value?.let { result ->
        result.getOrNull()?.result?.newslist?.let { 
            MainScreen(news = it)
        }
    }
//    dataState.value?.let { result ->
//        result.getOrNull()?.result?.newslist?.let {
//            val all = App.database.newsItemDao().getAll()
//            MainScreen(all)
//        }
////        result.getOrNull()?.let {
////            MainScreen(news = it)
////        }
//    }

//    val all = App.database.newsItemDao().getAll()
//    Log.v("list","The data list size is :"+all.size)
//    all?.let {
//        MainScreen(news = it)
//    }

//    val itemList = App.database.newsItemDao().getAll()
//    Log.v("MainActivity","The itemList size is :"+itemList);
//    App.database.newsItemDao().getAll()?.let { result->
//        result.isNullOrEmpty()?.let {
//            MainScreen(news = result)
//        }
//
//    }
}

@Composable
fun BodyContent(news:List<NewsItem>,modifier: Modifier = Modifier){
    LazyColumn(
        state = rememberLazyListState(),
        modifier = modifier.padding(8.dp)
    ) {
        items(news) { new ->
            Column(modifier = Modifier.padding(8.dp)) {
                Text(
                    text = new.title,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(0.dp, 10.dp)
                )
                Text(text = new.source, fontSize = 12.sp)
//                Row(modifier = Modifier.padding(0.dp, 10.dp)) {
//                    Text(text = new.description, fontSize = 12.sp)
//                    Text(
//                        text = new.ctime,
//                        fontSize = 12.sp,
//                        modifier = Modifier.padding(8.dp, 0.dp)
//                    )
//                }
            }
            Divider(
                modifier = Modifier.padding(horizontal = 8.dp),
                color = colorResource(id = R.color.black).copy(alpha = 0.08f)
            )
        }
    }
}

@Composable
fun Greeting(name: String) {
    Text(text = "Hello $name!")
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    GoodNewsTheme {
        Greeting("Android")
    }
}