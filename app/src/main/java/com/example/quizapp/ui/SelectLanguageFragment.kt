package com.example.quizapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.quizapp.R
import com.example.quizapp.adapter.OnBoardingAdapter
import com.example.quizapp.databinding.FragmentSelectLanguageBinding
import com.example.quizapp.model.OnBoardingItem
import com.example.quizapp.utils.NavUtils
import com.example.quizapp.utils.StepUtils

class SelectLanguageFragment : Fragment() {
    private lateinit var binding: FragmentSelectLanguageBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSelectLanguageBinding.inflate(inflater)
        StepUtils.updateProgress(binding.indicatorTopBar.stepProgress, 1)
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
            findNavController().navigate(R.id.action_selectLanguageFragment_to_selectReasonFragment)
        }
        return binding.root
    }


}
