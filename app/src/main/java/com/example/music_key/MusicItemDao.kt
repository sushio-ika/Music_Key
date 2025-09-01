package com.example.music_key

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MusicItemDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertItem(musicItem: MusicItem)

    @Update
    suspend fun updateItem(musicItem: MusicItem)

    @Delete
    suspend fun deleteItem(musicItem: MusicItem)

    @Query("SELECT * FROM music_items_table ORDER BY title ASC")
    fun getAllItemsSortedByTitleAsc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY title DESC")
    fun getAllItemsSortedByTitleDesc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY singer ASC")
    fun getAllItemsSortedBySingerAsc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY singer DESC")
    fun getAllItemsSortedBySingerDesc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY created_at DESC")
    fun getAllItemsSortedByCreatedAtDesc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY created_at ASC")
    fun getAllItemsSortedByCreatedAtAsc(): Flow<List<MusicItem>>


    @Query("SELECT * FROM music_items_table ORDER BY max_key ASC") // 文字列ソートになる
    fun getAllItemsSortedByMaxKeyAsc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY max_key DESC") // 文字列ソートになる
    fun getAllItemsSortedByMaxKeyDesc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY min_key ASC") // 文字列ソートになる
    fun getAllItemsSortedByMinKeyAsc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY min_key DESC") // 文字列ソートになる
    fun getAllItemsSortedByMinKeyDesc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY mode_key ASC") // 文字列ソートになる
    fun getAllItemsSortedByModeKeyAsc(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY mode_key DESC") // 文字列ソートになる
    fun getAllItemsSortedByModeKeyDesc(): Flow<List<MusicItem>>

}