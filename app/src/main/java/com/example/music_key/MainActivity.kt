package com.example.music_key // あなたのアプリのパッケージ名

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater // LayoutInflater をインポート
import android.widget.EditText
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

class MainActivity : AppCompatActivity() {

    private lateinit var musicKeyViewModel: MusicKeyViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var musicKeyListAdapter: MusicKeyListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ViewModelの初期化
        musicKeyViewModel = ViewModelProvider(this)[MusicKeyViewModel::class.java] // 推奨される書き方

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
        musicKeyViewModel.allItemsSortedByTitle.observe(this) { items ->
            items?.let {
                Log.d("MainActivity", "Data updated, item count: ${it.size}")
                musicKeyListAdapter.submitList(it.toList()) // ListAdapterは新しいリストのコピーを渡すのが安全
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

    private fun showAddItemDialog() {
        // LayoutInflater を AlertDialog.Builder の context 経由で取得するか、this.layoutInflater を使う
        val dialogView = LayoutInflater.from(this).inflate(R.layout.add_todo, null)
        val txtTitle: EditText = dialogView.findViewById(R.id.md_title)
        val txtSinger: EditText = dialogView.findViewById(R.id.md_singer)
        val txtMaxKey: EditText = dialogView.findViewById(R.id.md_maxkey)
        val txtMinKey: EditText = dialogView.findViewById(R.id.md_minkey)
        val txtModeKey: EditText = dialogView.findViewById(R.id.md_modekey)

        AlertDialog.Builder(this)
            .setTitle(getString(R.string.add_new_item)) // strings.xmlからタイトルを取得
            .setView(dialogView)
            .setPositiveButton(R.string.save) { _, _ ->
                val title = txtTitle.text.toString().trim()
                val singer = txtSinger.text.toString().trim()
                val maxKey = txtMaxKey.text.toString().trim()
                val minKey = txtMinKey.text.toString().trim()
                val modeKey = txtModeKey.text.toString().trim()

                if (title.isNotBlank() && singer.isNotBlank()) {
                    val newMusicItem = MusicItem(
                        title = title,
                        singer = singer,
                        maxKey = maxKey,
                        minKey = minKey,
                        modeKey = modeKey
                        // id と createdAt はデフォルト値または自動生成
                    )
                    musicKeyViewModel.insert(newMusicItem)
                    Log.d("MainActivity", "Adding item: $newMusicItem")
                } else {
                    Log.w("MainActivity", "Title or Singer is blank. Item not added.")
                    // ユーザーにフィードバックを表示することを検討 (Toastなど)
                }
            }
            .setNegativeButton(R.string.back, null)
            .show()
    }

    /* // --- オプション: アイテム編集ダイアログ (必要ならコメント解除して実装) ---
    private fun showEditItemDialog(musicItem: MusicItem) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.add_todo, null)
        val txtTitle: EditText = dialogView.findViewById(R.id.md_title)
        val txtSinger: EditText = dialogView.findViewById(R.id.md_singer)
        val txtMaxKey: EditText = dialogView.findViewById(R.id.md_maxkey)
        val txtMinKey: EditText = dialogView.findViewById(R.id.md_minkey)
        val txtModeKey: EditText = dialogView.findViewById(R.id.md_modekey)

        txtTitle.setText(musicItem.title)
        txtSinger.setText(musicItem.singer)
        txtMaxKey.setText(musicItem.maxKey)
        txtMinKey.setText(musicItem.minKey)
        txtModeKey.setText(musicItem.modeKey)

        AlertDialog.Builder(this)
            .setTitle(getString(R.string.dialog_edit_item_title))
            .setView(dialogView)
            .setPositiveButton(R.string.save) { _, _ ->
                val updatedTitle = txtTitle.text.toString().trim()
                val updatedSinger = txtSinger.text.toString().trim()
                val updatedMaxKey = txtMaxKey.text.toString().trim()
                val updatedMinKey = txtMinKey.text.toString().trim()
                val updatedModeKey = txtModeKey.text.toString().trim()

                if (updatedTitle.isNotBlank() && updatedSinger.isNotBlank()) {
                    val updatedItem = musicItem.copy(
                        title = updatedTitle,
                        singer = updatedSinger,
                        maxKey = updatedMaxKey,
                        minKey = updatedMinKey,
                        modeKey = updatedModeKey
                    )
                    musicKeyViewModel.update(updatedItem)
                    Log.d("MainActivity", "Updating item: $updatedItem")
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
    */

    /* // --- オプション: スワイプ削除 (必要ならコメント解除して実装) ---
    private fun setupItemTouchHelper() {
        val itemTouchHelperCallback = object : ItemTouchHelper.SimpleCallback(
            0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false // ドラッグはしない

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                if (position != RecyclerView.NO_POSITION) { // 有効なポジションか確認
                    val musicItemToDelete = musicKeyListAdapter.currentList[position]

                    AlertDialog.Builder(this@MainActivity)
                        .setTitle(R.string.delete)
                        .setMessage(getString(R.string.delete_item_confirmation, musicItemToDelete.title))
                        .setPositiveButton(R.string.delete) { _, _ ->
                            musicKeyViewModel.delete(musicItemToDelete)
                            Log.d("MainActivity", "Deleting item: $musicItemToDelete")
                        }
                        .setNegativeButton(R.string.cancel) { dialog, _ ->
                            musicKeyListAdapter.notifyItemChanged(position) // スワイプを元に戻す
                            dialog.dismiss()
                        }
                        .setCancelable(false)
                        .show()
                }
            }
        }
        ItemTouchHelper(itemTouchHelperCallback).attachToRecyclerView(recyclerView)
    }
    */
}
