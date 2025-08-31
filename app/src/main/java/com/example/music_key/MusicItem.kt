package com.example.music_key

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "music_items_table")
data class MusicItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "singer")
    val singer: String,

    @ColumnInfo(name = "max_key")
    val maxKey: String,

    @ColumnInfo(name = "min_key")
    val minKey: String,

    @ColumnInfo(name = "mode_key")
    val modeKey: String,

    @ColumnInfo(name = "created_at", defaultValue = "CURRENT_TIMESTAMP")
    val createdAt: Long = System.currentTimeMillis()
)