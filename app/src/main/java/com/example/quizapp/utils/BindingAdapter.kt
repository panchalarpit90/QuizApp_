package com.example.quizapp.utils

import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.databinding.BindingAdapter
import com.example.quizapp.R

@BindingAdapter("isSelectedCard")
fun setCardSelected(cardView: CardView, isSelected: Boolean) {
    cardView.isSelected = isSelected
    cardView.setBackgroundResource(R.drawable.onboarding_card_stroke)
}

@BindingAdapter("isSelectedText")
fun setTextSelected(textView: TextView, isSelected: Boolean) {
    textView.isSelected = isSelected
    textView.setTextColor(
        textView.context.getColorStateList(R.color.onboarding_text_color)
    )
}

@BindingAdapter("isSelectedIcon")
fun setIconSelected(imageView: ImageView, isSelected: Boolean) {
    imageView.isSelected = isSelected
    imageView.setImageResource(R.drawable.onboarding_icon_selector)
}