package com.example.news.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.news100.databinding.ItemCategoryBinding

class RecyclerViewAdapter(var backgroundImageList: List<String>, var onCategoryItemClick:(occasion: String)-> Unit) :
    RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        return ViewHolder(
            ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = backgroundImageList[position]

        holder.binding.text.text = item

        holder.binding.materialCardView3.setOnClickListener {
            onCategoryItemClick.invoke(item)

        }

    }

    override fun getItemCount(): Int {
        return backgroundImageList.size
    }

    class ViewHolder(var binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root)

}