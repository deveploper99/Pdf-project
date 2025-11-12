package com.example.pdfdoker.utils

import android.content.Context
import java.io.File

object FileUtils {
    fun getAllFiles(context: Context, dir: File = context.filesDir): List<File> {
        val files = mutableListOf<File>()
        dir.listFiles()?.forEach { file ->
            if (file.isFile) files.add(file)
            else files.addAll(getAllFiles(context, file))
        }
        return files
    }
}
