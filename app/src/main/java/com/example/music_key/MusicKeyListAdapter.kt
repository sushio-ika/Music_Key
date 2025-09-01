package com.example.music_key

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView // 例: アイテム表示にTextViewを使用する場合
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.music_key.R // Rクラスをインポート
import com.example.music_key.MusicItem // あなたのエンティティ

class MusicKeyListAdapter(
    private val onItemClicked: (MusicItem) -> Unit // アイテムクリック時のコールバック
) : ListAdapter<MusicItem, MusicKeyListAdapter.MusicItemViewHolder>(MusicItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MusicItemViewHolder {
        Log.d("Adapter", "onCreateViewHolder called")
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_music_key, parent, false)
        return MusicItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: MusicItemViewHolder, position: Int) {
        val currentItem = getItem(position)
        Log.d("Adapter", "onBindViewHolder called for position: $position, item: ${currentItem.title}")
        holder.bind(currentItem)
        holder.itemView.setOnClickListener { // ViewHolderのitemViewにクリックリスナーを設定
            onItemClicked(currentItem)
        }
    }

    class MusicItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // list_item_music_key.xmlを参照
        private val titleTextView: TextView = itemView.findViewById(R.id.item_title)
        private val singerTextView: TextView = itemView.findViewById(R.id.item_singer)
        private val maxKeyTextView: TextView = itemView.findViewById(R.id.item_max_key)
        private val minKeyTextView: TextView = itemView.findViewById(R.id.item_min_key)
        private val modeKeyTextView: TextView = itemView.findViewById(R.id.item_mode_key)

        fun bind(musicItem: MusicItem) {
            Log.d("ViewHolder", "Binding item: ${musicItem.title}")
            titleTextView.text = musicItem.title
            singerTextView.text = musicItem.singer
            maxKeyTextView.text = musicItem.maxKey
            minKeyTextView.text = musicItem.minKey
            modeKeyTextView.text = musicItem.modeKey
        }
    }

    // DiffUtil.ItemCallback の実装
    class MusicItemDiffCallback : DiffUtil.ItemCallback<MusicItem>() {
        override fun areItemsTheSame(oldItem: MusicItem, newItem: MusicItem): Boolean {
            return oldItem.id == newItem.id // 主キーでアイテムが同じか比較
        }

        override fun areContentsTheSame(oldItem: MusicItem, newItem: MusicItem): Boolean {
            return oldItem == newItem // データクラスなので内容が同じか比較
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<MusicItem>() {
        override fun areItemsTheSame(oldItem: MusicItem, newItem: MusicItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: MusicItem, newItem: MusicItem): Boolean {
            return oldItem == newItem
        }
    }
}