package com.example.myapplication.ui.adapter

import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.Product

class ProductViewHolder(itemView: View, private val onClick: () -> Unit) : RecyclerView.ViewHolder(itemView) {
    private val productName: TextView = itemView.findViewById(R.id.nameProduct)
    private val productPrice: TextView = itemView.findViewById(R.id.priceProduct)
    private val productDescription: TextView = itemView.findViewById(R.id.descriptionProduct)
    private val productAvailable: TextView = itemView.findViewById(R.id.=availableProduct)
    private val actionView: View = itemView.findViewById(R.id.actionView)


    fun bind(product: Product) {
        productName.text = product.name
        productPrice.text = product.price.toString()
        productDescription.text = product.description
        productAvailable.text = if (product.available) "Sem estoque" else "Disponivel"

        actionView.setOnClickListener {
            Log.i("click", "fui clicado, ${product.id}")
            onClick()
        }

    }
}