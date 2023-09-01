package com.example.designpatternsexercicse

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.designpatternsexercicse.databinding.ItemListBinding

class RecycleAdapter(private val list: List<String>?) :
    RecyclerView.Adapter<RecycleAdapter.MyViewHolder>() {


    private var positionEventListener: ((Int) -> Unit)?  = null

    fun addItemClickEventListener(listener: ((Int) -> Unit))  {
        this.positionEventListener = listener
    }

    override fun getItemCount(): Int = list?.size ?: 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemListBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(position)
    }

    inner class MyViewHolder(private val binding: ItemListBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.tvTitle.run {
                text = list?.get(position) ?: ""
                setOnClickListener {
                    positionEventListener?.invoke(position)
                }
            }
        }
    }
}