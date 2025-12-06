package com.example.agrisetu

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.*
import android.widget.*
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText

class SearchFragment : Fragment() {

    private lateinit var searchEditText: TextInputEditText
    private lateinit var gridRecommendations: GridLayout
    private lateinit var searchResultsContainer: LinearLayout
    private lateinit var tvRecommended: TextView

    private val recommendations = listOf(
        Recommendation("Wheat", R.drawable.ic_crop_wheat1, "High-quality wheat grains, perfect for milling.", "₹2,000/quintal"),
        Recommendation("Rice", R.drawable.ic_crop_rice1, "Premium quality Basmati rice.", "₹6,000/quintal"),
        Recommendation("Corn", R.drawable.ic_crop_corn1, "Fresh and sweet corn on the cob.", "₹1,500/quintal"),
        Recommendation("Mustard", R.drawable.ic_crop_mustard1, "Black mustard seeds for oil extraction and spices.", "₹5,500/quintal"),
        Recommendation("Ragi", R.drawable.ic_crop_ragi1, "Nutritious finger millet (Ragi).", "₹3,500/quintal"),
        Recommendation("Paddy", R.drawable.ic_crop_paddy1, "Raw paddy for rice production.", "₹1,800/quintal")
    )

    private val productList = listOf(
        "Organic Fertilizer",
        "Tractor Oil",
        "Farm Tools Kit",
        "Pesticide Spray",
        "Irrigation Pipe",
        "Hybrid Seeds",
        "Solar Water Pump"
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_search, container, false)

        searchEditText = view.findViewById(R.id.etSearch)
        gridRecommendations = view.findViewById(R.id.gridRecommendations)
        searchResultsContainer = view.findViewById(R.id.searchResultsContainer)
        tvRecommended = view.findViewById(R.id.tvRecommended)

        populateRecommendations()
        setupSearchListener()

        return view
    }

    private fun setupSearchListener() {
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                if (query.isEmpty()) {
                    gridRecommendations.visibility = View.VISIBLE
                    tvRecommended.visibility = View.VISIBLE
                    searchResultsContainer.visibility = View.GONE
                } else {
                    showResults(query)
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun showResults(query: String) {
        searchResultsContainer.removeAllViews()

        val filteredProducts = productList.filter { it.contains(query, ignoreCase = true) }
        val filteredCrops = recommendations.filter { it.name.contains(query, ignoreCase = true) }

        val allResults = filteredProducts.map { Triple(it, 0, "") } +
                filteredCrops.map { Triple(it.name, it.imageRes, "crop") }

        gridRecommendations.visibility = View.GONE
        tvRecommended.visibility = View.GONE
        searchResultsContainer.visibility = View.VISIBLE

        if (allResults.isEmpty()) {
            val noResult = TextView(requireContext()).apply {
                text = "No results found"
                textSize = 16f
                setTextColor(ContextCompat.getColor(requireContext(), android.R.color.darker_gray))
                setPadding(16, 24, 16, 24)
                gravity = Gravity.CENTER
            }
            searchResultsContainer.addView(noResult)
        } else {
            allResults.forEach { (name, imageRes, type) ->
                val layout = LinearLayout(requireContext()).apply {
                    orientation = LinearLayout.HORIZONTAL
                    setPadding(16, 16, 16, 16)
                    gravity = Gravity.CENTER_VERTICAL
                    isClickable = true
                    setBackgroundResource(android.R.drawable.list_selector_background)
                }

                if (imageRes != 0) {
                    val img = ImageView(requireContext()).apply {
                        layoutParams = LinearLayout.LayoutParams(100, 100)
                        setImageResource(imageRes)
                        setPadding(0, 0, 20, 0)
                    }
                    layout.addView(img)
                }

                val text = TextView(requireContext()).apply {
                    this.text = name
                    textSize = 18f
                    setTextColor(ContextCompat.getColor(requireContext(), android.R.color.black))
                }
                layout.addView(text)

                if (type == "crop") {
                    layout.setOnClickListener {
                        val recommendation = recommendations.find { it.name == name }
                        if (recommendation != null) {
                            val fragment = CropDetailFragment()
                            val bundle = Bundle().apply {
                                putString("cropName", recommendation.name)
                                putString("cropDescription", recommendation.description)
                                putString("cropPrice", recommendation.price)
                                putInt("cropImage", recommendation.imageRes)
                            }
                            fragment.arguments = bundle
                            requireActivity().supportFragmentManager.beginTransaction()
                                .replace(R.id.frameContainer, fragment)
                                .addToBackStack(null)
                                .commit()
                        }
                    }
                }

                searchResultsContainer.addView(layout)
            }
        }
    }

    private fun populateRecommendations() {
        gridRecommendations.removeAllViews()

        for ((index, item) in recommendations.withIndex()) {
            val card = MaterialCardView(requireContext()).apply {
                layoutParams = GridLayout.LayoutParams().apply {
                    width = 0
                    columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                    setMargins(8, 8, 8, 8)
                }
                radius = 24f
                cardElevation = 8f
                isClickable = true
                foreground = AppCompatResources.getDrawable(requireContext(), android.R.drawable.list_selector_background)
            }

            val innerLayout = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 16, 16, 16)
                gravity = Gravity.CENTER
            }

            val imageView = ImageView(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(160, 160)
                setImageResource(item.imageRes)
            }

            val textView = TextView(requireContext()).apply {
                text = item.name
                textSize = 16f
                setPadding(0, 8, 0, 0)
                setTextColor(ContextCompat.getColor(requireContext(), android.R.color.black))
            }

            innerLayout.addView(imageView)
            innerLayout.addView(textView)
            card.addView(innerLayout)
            gridRecommendations.addView(card)

            // Fade animation
            card.alpha = 0f
            card.animate().alpha(1f).setDuration(400).setStartDelay(index * 100L).start()

            card.setOnClickListener {
                val fragment = CropDetailFragment()
                val bundle = Bundle().apply {
                    putString("cropName", item.name)
                    putString("cropDescription", item.description)
                    putString("cropPrice", item.price)
                    putInt("cropImage", item.imageRes)
                }
                fragment.arguments = bundle
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.frameContainer, fragment)
                    .addToBackStack(null)
                    .commit()
            }
        }
    }
}
