package com.example.music_key

import android.app.Application // Application を使う場合は AndroidViewModel のまま
import androidx.lifecycle.* // ViewModel, LiveData, MutableLiveData, switchMap, viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// SortOrder enum はそのまま (または ViewModel の外の別ファイルに定義しても良い)
enum class SortOrder {
    TITLE_ASC, TITLE_DESC,
    SINGER_ASC, SINGER_DESC,
    MAX_KEY_ASC, MAX_KEY_DESC,
    MIN_KEY_ASC, MIN_KEY_DESC,
    MODE_KEY_ASC, MODE_KEY_DESC,
    CREATED_AT_DESC, CREATED_AT_ASC
}

class MusicKeyViewModel(private val repository: MusicItemRepository) : ViewModel() {

    private val _currentSortOrder = MutableLiveData<SortOrder>(SortOrder.CREATED_AT_DESC)
    val currentSortOrder: LiveData<SortOrder> = _currentSortOrder

    val allItemsSorted: LiveData<List<MusicItem>> = _currentSortOrder.switchMap { sortOrder ->
        when (sortOrder) {
            SortOrder.TITLE_ASC -> repository.getAllItemsSortedByTitleAsc()
            SortOrder.TITLE_DESC -> repository.getAllItemsSortedByTitleDesc()
            SortOrder.SINGER_ASC -> repository.getAllItemsSortedBySingerAsc()
            SortOrder.SINGER_DESC -> repository.getAllItemsSortedBySingerDesc()
            SortOrder.MAX_KEY_ASC -> repository.getAllItemsSortedByMaxKeyAsc()
            SortOrder.MAX_KEY_DESC -> repository.getAllItemsSortedByMaxKeyDesc()
            SortOrder.MIN_KEY_ASC -> repository.getAllItemsSortedByMinKeyAsc()
            SortOrder.MIN_KEY_DESC -> repository.getAllItemsSortedByMinKeyDesc()
            SortOrder.MODE_KEY_ASC -> repository.getAllItemsSortedByModeKeyAsc()
            SortOrder.MODE_KEY_DESC -> repository.getAllItemsSortedByModeKeyDesc()
            SortOrder.CREATED_AT_DESC -> repository.getAllItemsSortedByCreatedAtDesc()
            SortOrder.CREATED_AT_ASC -> repository.getAllItemsSortedByCreatedAtAsc()
        }
    }

    fun setSortOrder(sortOrder: SortOrder) {
        _currentSortOrder.value = sortOrder
    }

    fun insert(item: MusicItem) = viewModelScope.launch(Dispatchers.IO) { // Dispatchers.IO は Repository 内で行うのがより良い
        repository.insert(item)
    }

    fun update(item: MusicItem) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(item)
    }

    fun delete(item: MusicItem) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(item)
    }
}

class MusicKeyViewModelFactory(private val repository: MusicItemRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MusicKeyViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MusicKeyViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}