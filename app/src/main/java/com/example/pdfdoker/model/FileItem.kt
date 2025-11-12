package com.example.pdfdoker.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.File

@Entity(tableName = "files")
data class FileItem(
    @PrimaryKey val path: String,
    val name: String,
    val sizeKB: Long,
    val type: String
) {
    companion object {
        fun fromFile(file: File): FileItem {
            val type = when {
                file.name.endsWith(".pdf", true) -> "PDF"
                file.name.endsWith(".docx", true) -> "Word"
                file.name.endsWith(".xlsx", true) -> "Excel"
                file.name.endsWith(".ppt", true) -> "PPT"
                file.name.endsWith(".txt", true) -> "Text"
                file.name.endsWith(".zip", true) -> "Zip"
                else -> "Other"
            }
            return FileItem(file.absolutePath, file.name, file.length() / 1024, type)
        }
    }
}
