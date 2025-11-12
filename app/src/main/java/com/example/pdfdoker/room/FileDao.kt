package com.example.pdfdoker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.pdfdoker.model.FileItem

@Dao
interface FileDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(files: List<FileItem>)

    @Query("SELECT * FROM files")
    suspend fun getAllFiles(): List<FileItem>

    @Query("SELECT * FROM files WHERE type = :fileType")
    suspend fun getFilesByType(fileType: String): List<FileItem>

    @Query("DELETE FROM files")
    suspend fun clearAll()
}
