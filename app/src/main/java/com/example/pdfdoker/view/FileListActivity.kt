package com.example.pdfdoker.view

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pdfdoker.adapter.FileAdapter
import com.example.pdfdoker.model.FileItem
import com.example.pdfdoker.databinding.ActivityFileListBinding
import com.example.pdfdoker.model.FileItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class FileListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFileListBinding
    private lateinit var adapter: FileAdapter
    private val fileList = mutableListOf<FileItem>()

    private val allowedExtensions = listOf("pdf", "doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "zip")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFileListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = FileAdapter(fileList) { file -> openFile(file) }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        checkPermissionAndLoadFiles()
    }

    private fun checkPermissionAndLoadFiles() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
                intent.data = Uri.parse("package:$packageName")
                startActivity(intent)
                return
            }
        }
        loadFilesInBackground()
    }

    private fun loadFilesInBackground() {
        CoroutineScope(Dispatchers.Main).launch {
            val files =
                withContext(Dispatchers.IO) { getAllFiles(Environment.getExternalStorageDirectory()) }
            fileList.clear()
            fileList.addAll(files)
            adapter.notifyDataSetChanged()
        }
    }

    private fun getAllFiles(dir: File): List<FileItem> {
        val result = mutableListOf<FileItem>()
        val files = dir.listFiles() ?: return result

        files.forEach { file ->
            if (file.isFile && allowedExtensions.contains(file.extension.lowercase())) {
                result.add(
                    FileItem(
                        file.name,
                        file.absolutePath,
                        file.length(),
                        file.extension.lowercase()
                    )
                )
            } else if (file.isDirectory) {
                result.addAll(getAllFiles(file))
            }
        }
        return result
    }

    private fun openFile(file: FileItem) {
        val f = File(file.path)
        val uri: Uri = FileProvider.getUriForFile(this, "$packageName.provider", f)
        val intent = Intent(Intent.ACTION_VIEW)
        intent.setDataAndType(uri, "*/*")
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        startActivity(Intent.createChooser(intent, "Open with"))
    }
}