package com.example.quizapp.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.quizapp.R
import com.example.quizapp.databinding.OnBoardingItemViewBinding
import com.example.quizapp.model.OnBoardingItem

class OnBoardingAdapter(private val continueButton: Button) :
    ListAdapter<OnBoardingItem, OnBoardingAdapter.OnBoardingViewHolder>(DiffUtilCallback()) {
    private var selectedPosition = -1

    inner class OnBoardingViewHolder(val binding: OnBoardingItemViewBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnBoardingViewHolder {
        val binding = OnBoardingItemViewBinding.inflate(
            LayoutInflater.from(parent.context), parent,
            false
        )
        return OnBoardingViewHolder(binding)
    }

    @SuppressLint("RecyclerView")
    override fun onBindViewHolder(holder: OnBoardingViewHolder, position: Int) {
        val item = getItem(position)
        val isSelected = position == selectedPosition

        holder.binding.item = item
        holder.binding.isSelected = isSelected

        holder.binding.root.setOnClickListener {
            val previousSelected = selectedPosition
            selectedPosition = position

            if (previousSelected != -1) notifyItemChanged(previousSelected)
            notifyItemChanged(selectedPosition)

            continueButton.isEnabled = true
            continueButton.setBackgroundResource(R.drawable.button_bg)
        }

        holder.binding.executePendingBindings()
    }

    class DiffUtilCallback : DiffUtil.ItemCallback<OnBoardingItem>() {
        override fun areItemsTheSame(oldItem: OnBoardingItem, newItem: OnBoardingItem): Boolean {
            return oldItem.title == newItem.title
        }

        override fun areContentsTheSame(oldItem: OnBoardingItem, newItem: OnBoardingItem): Boolean {
            return oldItem == newItem
        }
    }
}
