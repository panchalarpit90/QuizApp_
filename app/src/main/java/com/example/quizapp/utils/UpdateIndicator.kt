package com.example.quizapp.utils

import android.widget.Button
import android.widget.ProgressBar
import androidx.fragment.app.Fragment

object StepUtils {

    private const val totalSteps = 5

    fun updateProgress(progressBar: ProgressBar, stepNumber: Int) {
        val percent = (stepNumber * 100) / totalSteps
        progressBar.setProgress(percent, true)
    }
}

object NavUtils {

    fun setupBackNavigation(fragment: Fragment, backButton: Button) {
        backButton.setOnClickListener {
            fragment.requireActivity()
                .onBackPressedDispatcher
                .onBackPressed()
        }
    }
}

