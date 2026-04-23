package com.example.appporrasjoaquin.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appporrasjoaquin.databinding.ItemProductoBinding
import com.bumptech.glide.Glide
import com.example.appporrasjoaquin.retrofit.response.ProductoResponse

class ProductoAdapter(private var lista: List<ProductoResponse>) :
    RecyclerView.Adapter<ProductoAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemProductoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = lista[position]
        holder.binding.tvTitulo.text = producto.title
        holder.binding.tvPrecio.text = "S/. ${producto.price}"
        holder.binding.tvCategoria.text = producto.category


        Glide.with(holder.itemView.context)
            .load(producto.image)
            .into(holder.binding.ivProducto)
    }

    override fun getItemCount() = lista.size
}