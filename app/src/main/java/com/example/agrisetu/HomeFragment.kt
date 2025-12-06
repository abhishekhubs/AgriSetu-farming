package com.example.agrisetu

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.*
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.gms.location.LocationServices
import com.squareup.picasso.Picasso
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory

class HomeFragment : Fragment() {

    private lateinit var tvWeather: TextView
    private lateinit var tvCondition: TextView
    private lateinit var ivWeatherIcon: ImageView

    private val handler = Handler(Looper.getMainLooper())
    private val updateInterval: Long = 10 * 60 * 1000 // 10 minutes

    private val apiKey = "YOUR_OPENWEATHERMAP_API_KEY"

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            getWeather()
        } else {
            tvWeather.text = "Permission denied"
        }
    }

    private val updateRunnable = object : Runnable {
        override fun run() {
            getWeather()
            handler.postDelayed(this, updateInterval)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        tvWeather = view.findViewById(R.id.tvWeather)
        tvCondition = view.findViewById(R.id.tvCondition)
        ivWeatherIcon = view.findViewById(R.id.ivWeatherIcon)

        val btnAgrisetu = view.findViewById<MaterialButton>(R.id.btnAgrisetu)
        val btnPurchase = view.findViewById<MaterialButton>(R.id.btnPurchase)

        btnAgrisetu.setOnClickListener {
            val currentFragment = parentFragmentManager.findFragmentById(R.id.fragment_container)
            if (currentFragment !is HomeFragment) {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, HomeFragment())
                    .commit()
            }
        }

        btnPurchase.setOnClickListener { /* Optional */ }

        handler.post(updateRunnable) // start weather updates
        return view
    }

    private fun getWeather() {
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    if (location != null) fetchWeather(location.latitude, location.longitude)
                    else tvWeather.text = "Location not found"
                }
            }
            else -> {
                requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }

    private fun fetchWeather(lat: Double, lon: Double) {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(WeatherService::class.java)
        service.getWeather(lat, lon, "metric", apiKey).enqueue(object : Callback<WeatherResponse> {
            override fun onResponse(call: Call<WeatherResponse>, response: Response<WeatherResponse>) {
                if (response.isSuccessful) {
                    val weather = response.body()
                    val temp = weather?.main?.temp
                    val description = weather?.weather?.firstOrNull()?.description
                    val icon = weather?.weather?.firstOrNull()?.icon

                    tvWeather.text = "Temperature: $temp°C"
                    tvCondition.text = description ?: ""
                    if (!icon.isNullOrEmpty()) {
                        val iconUrl = "https://openweathermap.org/img/wn/$icon@2x.png"
                        Picasso.get().load(iconUrl).into(ivWeatherIcon)
                    }
                } else tvWeather.text = "Failed to get weather"
            }

            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                tvWeather.text = "Error: ${t.message}"
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(updateRunnable)
    }
}
