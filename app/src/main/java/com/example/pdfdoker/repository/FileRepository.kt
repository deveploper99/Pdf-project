package com.example.pdfdoker.repository

import android.content.Context
import com.example.pdfdoker.data.FileDatabase
import com.example.pdfdoker.model.FileItem
import com.example.pdfdoker.utils.FileUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FileRepository(private val context: Context) {

    private val fileDao = FileDatabase.getDatabase(context).fileDao()

    suspend fun getFiles(type: String = "all"): List<FileItem> = withContext(Dispatchers.IO) {
        val cachedFiles = if (type == "all") fileDao.getAllFiles()
        else fileDao.getFilesByType(type)

        if (cachedFiles.isNotEmpty()) return@withContext cachedFiles

        // If cache empty, scan storage
        val allFiles = FileUtils.getAllFiles(context).map { FileItem.fromFile(it) }
        fileDao.insertAll(allFiles) // Save to DB
        if (type == "all") allFiles else allFiles.filter { it.type.equals(type, true) }
    }
}
