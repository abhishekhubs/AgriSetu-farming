package com.example.agrisetu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.agrisetu.databinding.FragmentWeatherBinding

class WeatherFragment : Fragment() {

    private var _binding: FragmentWeatherBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWeatherBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // TODO: Implement real-time weather data fetching
        binding.tvTemperature.text = "25°C"
        binding.tvCondition.text = "Sunny"
        binding.ivWeatherIcon.setImageResource(R.drawable.ic_weather_sunny)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
