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

    @Query("SELECT * FROM music_items_table ORDER BY title ASC")
    fun getAllItemsSortedByTitle(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY CAST(max_key AS INTEGER) DESC")
    fun getAllItemsSortedByMaxKey(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table ORDER BY created_at DESC")
    fun getAllItemsSortedByDate(): Flow<List<MusicItem>>

    @Query("SELECT * FROM music_items_table WHERE id = :itemId")
    fun getItemById(itemId: Int): Flow<MusicItem?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: MusicItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllItems(items: List<MusicItem>)

    @Update
    suspend fun updateItem(item: MusicItem)

    @Delete
    suspend fun deleteItem(item: MusicItem)

    @Query("DELETE FROM music_items_table WHERE id = :itemId")
    suspend fun deleteItemById(itemId: Int)

    @Query("DELETE FROM music_items_table")
    suspend fun deleteAllItems()
}