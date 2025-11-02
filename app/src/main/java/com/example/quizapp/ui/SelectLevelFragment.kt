package com.example.quizapp.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.quizapp.R
import com.example.quizapp.adapter.OnBoardingAdapter
import com.example.quizapp.databinding.FragmentSelectLevelBinding
import com.example.quizapp.model.OnBoardingItem
import com.example.quizapp.utils.NavUtils
import com.example.quizapp.utils.StepUtils


class SelectLevelFragment : Fragment() {

    private lateinit var binding: FragmentSelectLevelBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSelectLevelBinding.inflate(inflater)

        StepUtils.updateProgress(binding.indicatorTopBar.stepProgress, 3)
        NavUtils.setupBackNavigation(this, binding.indicatorTopBar.backNavButton)

        val items = listOf(
            OnBoardingItem("Step 1: Introduction"),
            OnBoardingItem("Step 2: Choose Category"),
            OnBoardingItem("Step 3: Get Started"),
            OnBoardingItem("Step 4: Quiz Rules"),
            OnBoardingItem("Step 5: Final Setup")
        )
        binding.continueButton.isEnabled = false
        val adapter = OnBoardingAdapter(binding.continueButton)
        binding.onBoardingRecyclerView.adapter = adapter
        adapter.submitList(items)
        binding.continueButton.setOnClickListener {

        }
        return binding.root

    }


}