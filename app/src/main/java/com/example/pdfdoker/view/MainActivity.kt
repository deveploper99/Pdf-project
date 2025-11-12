package com.example.pdfdoker.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pdfdoker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Click listeners
        binding.boxAllFiles.setOnClickListener { openFileList("all") }
        binding.boxPdf.setOnClickListener { openFileList("pdf") }
        binding.boxPpt.setOnClickListener { openFileList("ppt") }
        binding.boxWord.setOnClickListener { openFileList("docx") }
        binding.boxExcel.setOnClickListener { openFileList("xlsx") }
        binding.boxSheets.setOnClickListener { openFileList("sheet") }
        binding.boxText.setOnClickListener { openFileList("txt") }
        binding.boxZip.setOnClickListener { openFileList("zip") }
        binding.boxSheetDup.setOnClickListener { openFileList("sheet") }
    }

    private fun openFileList(fileType: String) {
        val intent = Intent(this, FileListActivity::class.java)
        intent.putExtra("file_type", fileType)
        startActivity(intent)
    }
}
