package com.example.hnbook.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.hnbook.R
import com.example.hnbook.model.Book

class BookAdapter(var listBook : List<Book>): RecyclerView.Adapter<BookAdapter.BookViewHolder>() {
    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        var image : ImageView = itemView.findViewById(R.id.imageUrl_book)
        var title : TextView = itemView.findViewById(R.id.name_book)
        var price : TextView = itemView.findViewById(R.id.price_book)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BookAdapter.BookViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_book,parent,false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookAdapter.BookViewHolder, position: Int) {
        var book : Book = listBook.get(position)
        if (book!=null)
        {
            Glide.with(holder.itemView).load(book.title).into(holder.image)
            holder.title.setText(book.title)
            holder.price.setText(book.price.toString())
        }
    }

    override fun getItemCount(): Int {
        if(listBook.size==0)
            return 0
        return listBook.size
    }
}