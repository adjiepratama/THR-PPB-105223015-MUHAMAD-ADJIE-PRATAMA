package com.adjiepratama.aplikasiadjiepratama

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.adjiepratama.aplikasiadjiepratama.databinding.ItemAnnouncementBinding

// Menggunakan ListAdapter dan Lambda untuk item click sesuai kriteria PDF
class AnnouncementAdapter(private val onItemClick: (Int) -> Unit) :
    ListAdapter<Announcement, AnnouncementAdapter.ViewHolder>(DiffCallback()) {

    class ViewHolder(val binding: ItemAnnouncementBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAnnouncementBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.binding.apply {
            tvTitle.text = item.title
            tvDate.text = item.date
            tvCategory.text = item.category

            // Mengirim ID saat item diklik
            root.setOnClickListener { onItemClick(item.id) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Announcement>() {
        override fun areItemsTheSame(oldItem: Announcement, newItem: Announcement) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Announcement, newItem: Announcement) = oldItem == newItem
    }
}