package com.example.recyclerview_lesson5.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview_lesson5.R
import com.example.recyclerview_lesson5.adapters.ProductAdapter
import com.example.recyclerview_lesson5.dialogs.ItemDetailDialog
import com.example.recyclerview_lesson5.models.Product

class ProductsFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter
    private val products = mutableListOf<Product>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_products, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        setupRecyclerView()
        loadProducts()
    }

    private fun setupRecyclerView() {
        adapter = ProductAdapter(products) { product ->
            showDetailDialog(product)
        }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun loadProducts() {
        products.clear()
        products.addAll(
            listOf(
                Product(1, "Смартфон Samsung Galaxy", "Современный смартфон с отличной камерой и производительностью"),
                Product(2, "Ноутбук Dell XPS", "Мощный ноутбук для работы и развлечений"),
                Product(3, "Наушники Sony WH-1000XM5", "Беспроводные наушники с шумоподавлением"),
                Product(4, "Планшет Apple iPad", "Универсальный планшет для учебы и творчества"),
                Product(5, "Умные часы Apple Watch", "Фитнес-трекер и смарт-часы в одном устройстве"),
                Product(6, "Камера Canon EOS", "Профессиональная зеркальная камера"),
                Product(7, "Клавиатура Logitech MX Keys", "Механическая клавиатура для комфортной работы"),
                Product(8, "Мышь Logitech MX Master", "Эргономичная беспроводная мышь"),
                Product(9, "Монитор LG UltraWide", "Широкоформатный монитор для продуктивности"),
                Product(10, "Принтер HP LaserJet", "Лазерный принтер для офиса и дома")
            )
        )
        adapter.updateData(products)
    }

    private fun showDetailDialog(product: Product) {
        val dialog = ItemDetailDialog.newInstance(
            product.id,
            product.title,
            product.description,
            "Product"
        )
        dialog.show(parentFragmentManager, "ProductDetailDialog")
    }
}