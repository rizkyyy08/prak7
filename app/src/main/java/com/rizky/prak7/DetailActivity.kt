package com.rizky.prak7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import com.bumptech.glide.Glide
import com.rizky.prak7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val TAG = "DetailActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Book Detail"
        binding.toolbar.setNavigationOnClickListener { onBackPressed() }

        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("EXTRA_RELEASE_DATE")
        val description = intent.getStringExtra("description")
        val author = intent.getStringExtra("author")
        val pages = intent.getIntExtra("pages", 0)
        val imageUrl = intent.getStringExtra("imageUrl")

        Log.d(TAG, "Release Date: $releaseDate")

        binding.txtDetailTitle.text = title
        binding.txtDetailAuthor.text = author
        if (!releaseDate.isNullOrBlank()) {
            binding.txtDetailRelease.text = "Tanggal Rilis: $releaseDate"
        } else {
            binding.txtDetailRelease.text = "Tanggal Rilis: Tidak tersedia"
        }
        binding.txtDetailDesc.text = description
        binding.txtDetailPages.text = "Pages: $pages"

        Glide.with(this)
            .load(imageUrl)
            .into(binding.imgDetailCover)
    }
}