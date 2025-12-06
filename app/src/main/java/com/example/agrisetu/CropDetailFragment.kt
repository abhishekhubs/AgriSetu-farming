package com.example.agrisetu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class CropDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_crop_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cropName = arguments?.getString("cropName")
        val cropDescription = arguments?.getString("cropDescription")
        val cropPrice = arguments?.getString("cropPrice")
        val cropImage = arguments?.getInt("cropImage")

        val cropImageView: ImageView = view.findViewById(R.id.cropImageView)
        val cropNameTextView: TextView = view.findViewById(R.id.cropNameTextView)
        val cropDescriptionTextView: TextView = view.findViewById(R.id.cropDescriptionTextView)
        val cropPriceTextView: TextView = view.findViewById(R.id.cropPriceTextView)

        cropImage?.let { cropImageView.setImageResource(it) }
        cropNameTextView.text = cropName
        cropDescriptionTextView.text = cropDescription
        cropPriceTextView.text = cropPrice

        val addToCartButton: Button = view.findViewById(R.id.addToCartButton)
        addToCartButton.setOnClickListener {
            val item = Recommendation(cropName!!, cropImage!!, cropDescription!!, cropPrice!!)
            Cart.addItem(item)
            Toast.makeText(requireContext(), "Added to cart", Toast.LENGTH_SHORT).show()

            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.frameContainer, CartFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}
