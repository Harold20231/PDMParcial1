package com.pdm0126.taller1_00073523

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pdmparcial1.Product

class Model : ViewModel() {
    var currentScreen by mutableStateOf("welcome")
    var order = mutableStateListOf<Product>()

    fun startOrder() {
        order.clear()
        currentScreen = "order"
    }

    fun addProduct(product: Product) {
        order.add(product)
    }
}