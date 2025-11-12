package com.example.pdfdoker.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pdfdoker.databinding.ItemFileBinding
import com.example.pdfdoker.model.FileItem

class FileAdapter : RecyclerView.Adapter<FileAdapter.FileViewHolder>() {

    private var files = listOf<FileItem>()

    fun setFiles(list: List<FileItem>) {
        files = list
        notifyDataSetChanged()
    }

    inner class FileViewHolder(val binding: ItemFileBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FileViewHolder {
        val binding = ItemFileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FileViewHolder, position: Int) {
        val file = files[position]
        holder.binding.fileName.text = file.name
        holder.binding.fileSize.text = "${file.sizeKB} KB"
        holder.binding.fileType.text = file.type
    }

    override fun getItemCount() = files.size
}
