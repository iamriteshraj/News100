package com.example.news.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.news100.databinding.ItemBinding
import com.example.news.model.Article

class AdapterOfHome(
    var context: Context,
    var newsList: ArrayList<Article> = ArrayList(),
    var goToWebView: (url: String) -> Unit
) : RecyclerView.Adapter<AdapterOfHome.ViewHolder>() {
    class ViewHolder(var binding: ItemBinding) : RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    }

    override fun getItemCount(): Int {
        return newsList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = newsList[position]

        holder.binding.itemPublishat.text = item.publishedAt
        holder.binding.itemauthor.text = item.author
        holder.binding.itemText.text = item.title
        holder.binding.itemcontext.text = item.description
        Glide.with(context)
            .load(item.urlToImage)
            .into(holder.binding.itemimage)

        holder.binding.cardview01.setOnClickListener {
            goToWebView.invoke(item.url)
        }

    }
}