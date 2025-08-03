package com.example.a7minutesworkout

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a7minutesworkout.databinding.ItemHistoryRowBinding
import androidx.core.graphics.toColorInt

class HistoryAdapter(private val items: ArrayList<String>):
    RecyclerView.Adapter<HistoryAdapter.ViewHolder>(){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(ItemHistoryRowBinding.inflate(
            LayoutInflater.from(parent.context),parent,false
            ))
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val date: String = items.get(position)
        holder.tvPosition.text = (position + 1).toString()
        holder.tvItem.text = date

        if (position % 2 == 0) {
            holder.llHistoryItemMain.setBackgroundColor(
                "#EBEBEB".toColorInt()
            )
        } else {
            holder.llHistoryItemMain.setBackgroundColor(
                "#FFFFFF".toColorInt()
            )
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }
    class ViewHolder(binding: ItemHistoryRowBinding): RecyclerView.ViewHolder(binding.root){
        val llHistoryItemMain = binding.llHistoryItemMain
        val tvItem = binding.tvItem
        val tvPosition =binding.tvPosition

    }
}
