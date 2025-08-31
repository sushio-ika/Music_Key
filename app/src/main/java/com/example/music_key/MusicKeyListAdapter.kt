package com.example.music_key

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
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_music_key, parent, false)
        return MusicItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: MusicItemViewHolder, position: Int) {
        val currentItem = getItem(position)
        holder.bind(currentItem)
        holder.itemView.setOnClickListener { // ViewHolderのitemViewにクリックリスナーを設定
            onItemClicked(currentItem)
        }
    }

    class MusicItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // アイテムレイアウト内のビューへの参照 (例)
        private val titleTextView: TextView = itemView.findViewById(R.id.md_title) // レイアウト内のIDに合わせる
        private val singerTextView: TextView = itemView.findViewById(R.id.md_singer) // レイアウト内のIDに合わせる
        // 他にも表示したいビューがあればここに追加

        fun bind(musicItem: MusicItem) {
            titleTextView.text = musicItem.title
            singerTextView.text = musicItem.singer
            // 他のデータをビューにセット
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
}