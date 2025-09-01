package com.example.music_key

import android.app.Application
import com.example.music_key.AppDatabase
import com.example.music_key.MusicItemRepository

class MusicKeyApplication : Application() {
    private val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { MusicItemRepository(database.musicItemDao()) }
}