package com.example.agrisetu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.agrisetu.databinding.FragmentCropRecommendationBinding

class CropRecommendationFragment : Fragment() {

    private var _binding: FragmentCropRecommendationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCropRecommendationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvCropRecommendations.layoutManager = LinearLayoutManager(requireContext())
        // TODO: Implement real-time crop recommendation data fetching
        val recommendations = listOf("Wheat", "Rice", "Maize", "Sugarcane")
        binding.rvCropRecommendations.adapter = CropRecommendationAdapter(recommendations)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
