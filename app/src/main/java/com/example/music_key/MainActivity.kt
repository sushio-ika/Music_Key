package com.example.music_key // あなたのアプリのパッケージ名

import android.app.Application
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater // LayoutInflater をインポート
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.observe
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.music_key.MusicItem
import com.example.music_key.MusicKeyListAdapter // あなたのアダプター
import com.example.music_key.MusicKeyViewModel // あなたのViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlin.jvm.java
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var musicKeyViewModel: MusicKeyViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var musicKeyListAdapter: MusicKeyListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ViewModelの初期化
        val application = application as MusicKeyApplication // Applicationクラスをキャスト
        val repository = application.repository

        // MusicKeyViewModelFactory を使って ViewModel を初期化
        val viewModelFactory = MusicKeyViewModelFactory(repository)
        musicKeyViewModel = ViewModelProvider(this, viewModelFactory).get(MusicKeyViewModel::class.java)
        musicKeyViewModel.allItemsSorted.observe(this) { items ->
            items?.let {
                musicKeyListAdapter.submitList(it)
            }
        }

        // RecyclerViewとAdapterのセットアップ
        recyclerView = findViewById(R.id.rv_music_items)
        musicKeyListAdapter = MusicKeyListAdapter { clickedItem ->
            // アイテムクリック時の処理 (例: 編集ダイアログを開く)
            Log.d("MainActivity", "Item clicked: ${clickedItem.title}")
            // showEditItemDialog(clickedItem) // 必要であればコメント解除して実装
        }
        recyclerView.adapter = musicKeyListAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // (オプション) 区切り線
        val itemDecoration = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        recyclerView.addItemDecoration(itemDecoration)

        // ViewModelからデータを監視し、変更があればUI (Adapter) を更新
        musicKeyViewModel.allItemsSorted.observe(this) { musicItems ->
            musicItems?.let { currentList ->
                Log.d("MainActivity", "Data updated, item count: ${currentList.size}")
                musicKeyListAdapter.submitList(currentList.toList())
            }
        }

        // 追加ボタン (FloatingActionButton) の処理
        val fabAdd: FloatingActionButton = findViewById(R.id.fab_add_music_item)
        fabAdd.setOnClickListener {
            showAddItemDialog()
        }

        // (オプション) スワイプで削除する機能
        // setupItemTouchHelper() // 必要であればコメント解除して実装
    }

    // 追加ボタン
    private fun showAddItemDialog() {
        val builder = AlertDialog.Builder(this)
        val inflater = LayoutInflater.from(this)
        val view = inflater.inflate(R.layout.add_todo, null) // あなたのダイアログレイアウト

        val txtTitle = view.findViewById<EditText>(R.id.md_title)
        val txtSinger = view.findViewById<EditText>(R.id.md_singer)

        val seekBarMaxKey = view.findViewById<SeekBar>(R.id.seekbar_max_key)
        val valueMaxKeyTextView = view.findViewById<TextView>(R.id.value_max_key)
        val seekBarMinKey = view.findViewById<SeekBar>(R.id.seekbar_min_key)
        val valueMinKeyTextView = view.findViewById<TextView>(R.id.value_min_key)
        val seekBarModeKey = view.findViewById<SeekBar>(R.id.seekbar_mode_key)
        val valueModeKeyTextView = view.findViewById<TextView>(R.id.value_mode_key)

        // SeekBarのmax値をKeyMappingのリストサイズに合わせて設定 (XMLで設定済みならここは不要な場合も)
        // ただし、KeyMappingのリストサイズを動的に取得して設定する方が安全
        val maxProgressValue = KeyMapping.KEY_NAMES1.size - 1
        seekBarMaxKey.max = maxProgressValue
        seekBarMinKey.max = maxProgressValue
        seekBarModeKey.max = maxProgressValue

        fun updateKeyNameTextView(progress: Int, textView: TextView) {
            textView.text = KeyMapping.getKeyName(progress)
        }

        // SeekBarの初期値を設定 (例: 中央値 or 特定の音)
        val initialProgress = KeyMapping.KEY_NAMES1.size / 2 // 例: 中央値
        // または特定の音名から取得:
        // val initialProgress = KeyMapping.getProgress("mid1C")

        seekBarMaxKey.progress = initialProgress
        seekBarMinKey.progress = initialProgress
        seekBarModeKey.progress = initialProgress

        // ★★★ 初期値をTextViewに表示 ★★★
        updateKeyNameTextView(seekBarMaxKey.progress, valueMaxKeyTextView)
        updateKeyNameTextView(seekBarMinKey.progress, valueMinKeyTextView)
        updateKeyNameTextView(seekBarModeKey.progress, valueModeKeyTextView)


        seekBarMaxKey.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // progress が変更されるたびにTextViewを更新
                if (fromUser) { // ユーザー操作による変更の場合のみ更新 (任意)
                    updateKeyNameTextView(progress, valueMaxKeyTextView)
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // スライダーを触り始めたときの処理
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // スライダーを離したときの処理
            }
        })

        seekBarMinKey.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    updateKeyNameTextView(progress, valueMinKeyTextView)
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        seekBarModeKey.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    updateKeyNameTextView(progress, valueModeKeyTextView)
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        builder.setView(view)
            .setTitle(R.string.add_new_item)
            .setPositiveButton(R.string.save) { _, _ ->
                val title = txtTitle.text.toString().trim()
                val singer = txtSinger.text.toString().trim()

                if (title.isBlank() || singer.isBlank()) {
                    Toast.makeText(this, "曲名と歌手名は必須です。", Toast.LENGTH_LONG).show()
                    // 必要であれば、ダイアログを閉じない処理を追加
                    return@setPositiveButton
                }

                // ★ 保存時には現在のSeekBarのprogressから音名を取得
                val maxKeyString = KeyMapping.getKeyName(seekBarMaxKey.progress)
                val minKeyString = KeyMapping.getKeyName(seekBarMinKey.progress)
                val modeKeyString = KeyMapping.getKeyName(seekBarModeKey.progress)

                Log.d("MainActivity", "Adding item: MusicItem(id=0, title=$title, singer=$singer, maxKey=$maxKeyString, minKey=$minKeyString, modeKey=$modeKeyString, createdAt=${System.currentTimeMillis()})")

                val newMusicItem = MusicItem(
                    title = title,
                    singer = singer,
                    maxKey = maxKeyString,
                    minKey = minKeyString,
                    modeKey = modeKeyString
                    // createdAtはMusicItemのデフォルト値で設定される
                )
                musicKeyViewModel.insert(newMusicItem)
                Toast.makeText(this, "保存しました", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.back) { dialog, _ ->
                dialog.cancel()
            }
        builder.create().show()
    }


    private fun showEditItemDialog(musicItem: MusicItem) {
        val builder = AlertDialog.Builder(this)
        val inflater = LayoutInflater.from(this)
        val view = inflater.inflate(R.layout.add_todo, null) // あなたのダイアログレイアウト

        val txtTitle = view.findViewById<EditText>(R.id.md_title)
        val txtSinger = view.findViewById<EditText>(R.id.md_singer)
        val seekBarMaxKey = view.findViewById<SeekBar>(R.id.seekbar_max_key)
        val valueMaxKeyTextView = view.findViewById<TextView>(R.id.value_max_key)
        val seekBarMinKey = view.findViewById<SeekBar>(R.id.seekbar_min_key)
        val valueMinKeyTextView = view.findViewById<TextView>(R.id.value_min_key)
        val seekBarModeKey = view.findViewById<SeekBar>(R.id.seekbar_mode_key)
        val valueModeKeyTextView = view.findViewById<TextView>(R.id.value_mode_key)

        val maxProgressValue = KeyMapping.KEY_NAMES1.size - 1
        seekBarMaxKey.max = maxProgressValue
        seekBarMinKey.max = maxProgressValue
        seekBarModeKey.max = maxProgressValue

        fun updateKeyNameTextView(progress: Int, textView: TextView) {
            textView.text = KeyMapping.getKeyName(progress)
        }

        // ★★★ 編集時は既存のデータをセット ★★★
        txtTitle.setText(musicItem.title)
        txtSinger.setText(musicItem.singer)

        // 音名からprogressを取得してSeekBarに設定
        seekBarMaxKey.progress = KeyMapping.getProgress(musicItem.maxKey)
        seekBarMinKey.progress = KeyMapping.getProgress(musicItem.minKey)
        seekBarModeKey.progress = KeyMapping.getProgress(musicItem.modeKey)

        // 初期値をTextViewに表示
        updateKeyNameTextView(seekBarMaxKey.progress, valueMaxKeyTextView)
        updateKeyNameTextView(seekBarMinKey.progress, valueMinKeyTextView)
        updateKeyNameTextView(seekBarModeKey.progress, valueModeKeyTextView)

        // ★★★ SeekBarのリスナー設定 (showAddItemDialogと同様) ★★★
        seekBarMaxKey.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) updateKeyNameTextView(progress, valueMaxKeyTextView)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        seekBarMinKey.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) updateKeyNameTextView(progress, valueMinKeyTextView)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        seekBarModeKey.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) updateKeyNameTextView(progress, valueModeKeyTextView)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })


        builder.setView(view)
            .setTitle("曲情報を編集") // タイトルを変更
            .setPositiveButton("更新") { _, _ ->
                val updatedTitle = txtTitle.text.toString().trim()
                val updatedSinger = txtSinger.text.toString().trim()

                if (updatedTitle.isBlank() || updatedSinger.isBlank()) {
                    Toast.makeText(this, "タイトルと歌手名は必須です。", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val updatedMaxKey = KeyMapping.getKeyName(seekBarMaxKey.progress)
                val updatedMinKey = KeyMapping.getKeyName(seekBarMinKey.progress)
                val updatedModeKey = KeyMapping.getKeyName(seekBarModeKey.progress)

                val updatedMusicItem = musicItem.copy(
                    title = updatedTitle,
                    singer = updatedSinger,
                    maxKey = updatedMaxKey,
                    minKey = updatedMinKey,
                    modeKey = updatedModeKey
                    // createdAtはcopy元から引き継がれる
                )
                musicKeyViewModel.update(updatedMusicItem)
                Toast.makeText(this, "更新しました", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("キャンセル") { dialog, _ ->
                dialog.cancel()
            }
        builder.create().show()
    }
}
