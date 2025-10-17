package com.example.myapplication.ui.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.myapplication.R
import com.example.myapplication.data.Product

class ProductAdapter(private val actionView: ()-> Unit) : ListAdapter<Product, ProductViewHolder>(ProductDiffCallback()){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_item_list, parent, false)

        Log.i("Create ViewHolder", "Criando ViewHolder")
        return ProductViewHolder(view, actionView)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
        Log.i("Ligando os dados", "Produto posicao $position")
    }
}