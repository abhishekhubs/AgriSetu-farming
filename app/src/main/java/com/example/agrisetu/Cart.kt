package com.example.agrisetu

object Cart {
    // Map of Recommendation to its quantity
    private val _items = mutableMapOf<Recommendation, Int>()
    val items: Map<Recommendation, Int>
        get() = _items

    fun addItem(item: Recommendation) {
        // If item is already in cart, increment quantity, otherwise add it with quantity 1
        _items[item] = (_items[item] ?: 0) + 1
    }

    fun removeItem(item: Recommendation) {
        _items.remove(item)
    }

    fun clearCart() {
        _items.clear()
    }

    fun increaseQuantity(item: Recommendation) {
        if (_items.containsKey(item)) {
            _items[item] = _items.getValue(item) + 1
        }
    }

    fun decreaseQuantity(item: Recommendation) {
        if (_items.containsKey(item)) {
            val currentQuantity = _items.getValue(item)
            if (currentQuantity > 1) {
                _items[item] = currentQuantity - 1
            } else {
                // If quantity is 1, remove the item
                removeItem(item)
            }
        }
    }
}