package com.kemas7.prak7

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kemas7.prak7.databinding.ItemBookBinding

class BookAdapter (private  val list: List<Book>):
    RecyclerView.Adapter<BookAdapter.ViewHolder>(){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class ViewHolder(private val binding: ItemBookBinding) // Gunakan private val
        : RecyclerView.ViewHolder(binding.root){

        fun bind (book: Book){
            Glide.with(binding.root.context)
                .load(book.coverImageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.imgCover)


            binding.txtTitle.text = book.title
            binding.txtReleaseDate.text = book.releaseDate


            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, DetailActivity::class.java).apply {
                    putExtra(DetailActivity.EXTRA_BOOK, book)
                }
                context.startActivity(intent)
            }
        }
    }
}