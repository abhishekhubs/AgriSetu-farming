package com.example.agrisetu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class CartFragment : Fragment() {

    private lateinit var cartRecyclerView: RecyclerView
    private lateinit var totalAmountTextView: TextView
    private lateinit var emptyCartTextView: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        cartRecyclerView = view.findViewById(R.id.cartRecyclerView)
        totalAmountTextView = view.findViewById(R.id.totalAmountTextView)
        val clearCartButton: Button = view.findViewById(R.id.clearCartButton)
        val buyNowButton: Button = view.findViewById(R.id.buyNowButton)

        cartRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        clearCartButton.setOnClickListener {
            Cart.clearCart()
            updateCartView()
        }

        buyNowButton.setOnClickListener {
            if (Cart.items.isNotEmpty()) {
                Toast.makeText(requireContext(), "Purchase successful!", Toast.LENGTH_SHORT).show()
                Cart.clearCart()
                updateCartView()
            } else {
                Toast.makeText(requireContext(), "Your cart is empty", Toast.LENGTH_SHORT).show()
            }
        }

        updateCartView()
    }

    private fun updateCartView() {
        val items = Cart.items

        if (items.isEmpty()) {
            cartRecyclerView.visibility = View.GONE
            totalAmountTextView.text = "Total: ₹0"
        } else {
            cartRecyclerView.visibility = View.VISIBLE
            val adapter = CartAdapter(items, this::updateCartView)
            cartRecyclerView.adapter = adapter

            var totalAmount = 0.0
            for ((item, quantity) in items) {
                try {
                    val priceString = item.price.replace(Regex("[^0-9.]"), "")
                    val price = priceString.toDouble()
                    totalAmount += price * quantity
                } catch (e: NumberFormatException) {
                    // Handle cases where price is not a valid number
                }
            }
            val format = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
            totalAmountTextView.text = "Total: ${format.format(totalAmount)}"
        }
    }
}
