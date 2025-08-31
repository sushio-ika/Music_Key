package com.example.music_key

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MusicKeyViewModel(application: Application) : AndroidViewModel(application) {

    private val musicItemDao: MusicItemDao
    val allItemsSortedByTitle: LiveData<List<MusicItem>>

    init {
        musicItemDao = AppDatabase.getDatabase(application).musicItemDao()
        allItemsSortedByTitle = musicItemDao.getAllItemsSortedByTitle().asLiveData()
    }

    fun insert(item: MusicItem) = viewModelScope.launch(Dispatchers.IO) {
        musicItemDao.insertItem(item)
    }

    fun update(item: MusicItem) = viewModelScope.launch(Dispatchers.IO) {
        musicItemDao.updateItem(item)
    }

    fun delete(item: MusicItem) = viewModelScope.launch(Dispatchers.IO) {
        musicItemDao.deleteItem(item)
    }

    fun getItemsSortedByMaxKey(): LiveData<List<MusicItem>> {
        return musicItemDao.getAllItemsSortedByMaxKey().asLiveData()
    }
}