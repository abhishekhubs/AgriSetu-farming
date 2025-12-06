package com.example.agrisetu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.agrisetu.databinding.FragmentGovernmentSchemesBinding

class GovernmentSchemesFragment : Fragment() {

    private var _binding: FragmentGovernmentSchemesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGovernmentSchemesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvGovernmentSchemes.layoutManager = LinearLayoutManager(requireContext())
        // TODO: Implement real-time government schemes data fetching
        val schemes = listOf("Pradhan Mantri Fasal Bima Yojana", "Kisan Credit Card", "Paramparagat Krishi Vikas Yojana")
        binding.rvGovernmentSchemes.adapter = GovernmentSchemesAdapter(schemes)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
