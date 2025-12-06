package com.example.agrisetu

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val items: Map<Recommendation, Int>,
    private val updateCart: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.cart_item, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items.keys.elementAt(position)
        val quantity = items.values.elementAt(position)
        holder.bind(item, quantity)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val itemNameTextView: TextView = itemView.findViewById(R.id.itemNameTextView)
        private val itemPriceTextView: TextView = itemView.findViewById(R.id.itemPriceTextView)
        private val quantityTextView: TextView = itemView.findViewById(R.id.quantityTextView)
        private val increaseButton: Button = itemView.findViewById(R.id.increaseButton)
        private val decreaseButton: Button = itemView.findViewById(R.id.decreaseButton)
        private val removeButton: Button = itemView.findViewById(R.id.removeButton)

        fun bind(item: Recommendation, quantity: Int) {
            itemNameTextView.text = item.name
            itemPriceTextView.text = item.price
            quantityTextView.text = quantity.toString()

            increaseButton.setOnClickListener {
                Cart.increaseQuantity(item)
                updateCart()
            }

            decreaseButton.setOnClickListener {
                Cart.decreaseQuantity(item)
                updateCart()
            }

            removeButton.setOnClickListener {
                Cart.removeItem(item)
                updateCart()
            }
        }
    }
}
