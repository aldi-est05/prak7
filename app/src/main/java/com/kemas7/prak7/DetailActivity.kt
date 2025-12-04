package com.kemas7.prak7

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.kemas7.prak7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_BOOK = "extra_book"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val book = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            intent.getSerializableExtra(EXTRA_BOOK, Book::class.java)
        } else {

            @Suppress("DEPRECATION")
            intent.getSerializableExtra(EXTRA_BOOK) as? Book
        }

        book?.let {

            binding.txtTitleDetail.text = it.title

            binding.txtOriginalTitleDetail.text = it.originalTitle

            binding.txtReleaseDateDetail.text = it.releaseDate

            binding.txtSynopsisDetail.text = it.descriptionText

            Glide.with(this)
                .load(it.coverImageUrl)
                .into(binding.imgCoverDetail)
        }
    }
}