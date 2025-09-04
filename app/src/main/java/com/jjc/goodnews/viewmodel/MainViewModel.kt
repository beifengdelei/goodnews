package com.jjc.goodnews.viewmodel

import androidx.lifecycle.ViewModel
import com.jjc.goodnews.repository.EpidemicNewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

//@HiltViewModel
//class MainViewModel @Inject constructor(repository: EpidemicNewsRepository):ViewModel() {
//    val result = repository.getEpidemicNews()
//}
@HiltViewModel
class MainViewModel @Inject constructor(
    repository: EpidemicNewsRepository
) : ViewModel() {
    val result = repository.getEpidemicNews()
}