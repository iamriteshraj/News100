package com.example.news.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.news.model.Article
import com.example.news.repo.NewsRepo
import com.example.news.utils.ConstantData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class FragmentHomeViewModel @Inject constructor(private val newsRepo: NewsRepo) : ViewModel() {


    private var _newsList: MutableLiveData<MutableList<Article>> = MutableLiveData(mutableListOf())
    var newsList: LiveData<MutableList<Article>> = _newsList


    fun fetchNews(query: String) {
        viewModelScope.launch {
            _newsList.value=arrayListOf()

            val result = newsRepo.getEverythingNews(query, ConstantData.apiKey)
            result?.articles?.let { _newsList.value = it as MutableList<Article>? }


        }
    }

    init {
        fetchNews("Politics")
    }
}