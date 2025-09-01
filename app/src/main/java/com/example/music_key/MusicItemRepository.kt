package com.example.music_key

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData

class MusicItemRepository(private val musicItemDao: MusicItemDao) {

    // ソート順に応じた LiveData を返すメソッド群
    fun getAllItemsSortedByTitleAsc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByTitleAsc().asLiveData()
    fun getAllItemsSortedByTitleDesc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByTitleDesc().asLiveData()
    fun getAllItemsSortedBySingerAsc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedBySingerAsc().asLiveData()
    fun getAllItemsSortedBySingerDesc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedBySingerDesc().asLiveData()
    fun getAllItemsSortedByMaxKeyAsc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByMaxKeyAsc().asLiveData()
    fun getAllItemsSortedByMaxKeyDesc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByMaxKeyDesc().asLiveData()
    fun getAllItemsSortedByMinKeyAsc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByMinKeyAsc().asLiveData()
    fun getAllItemsSortedByMinKeyDesc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByMinKeyDesc().asLiveData()
    fun getAllItemsSortedByModeKeyAsc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByModeKeyAsc().asLiveData()
    fun getAllItemsSortedByModeKeyDesc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByModeKeyDesc().asLiveData()
    fun getAllItemsSortedByCreatedAtDesc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByCreatedAtDesc().asLiveData()
    fun getAllItemsSortedByCreatedAtAsc(): LiveData<List<MusicItem>> = musicItemDao.getAllItemsSortedByCreatedAtAsc().asLiveData()

    suspend fun insert(musicItem: MusicItem) {
        musicItemDao.insertItem(musicItem)
    }

    suspend fun update(musicItem: MusicItem) {
        musicItemDao.updateItem(musicItem)
    }

    suspend fun delete(musicItem: MusicItem) {
        musicItemDao.deleteItem(musicItem)
    }
}