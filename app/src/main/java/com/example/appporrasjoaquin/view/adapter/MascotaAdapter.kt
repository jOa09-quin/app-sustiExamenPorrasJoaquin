package com.example.appporrasjoaquin.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appporrasjoaquin.databinding.ItemMascotasBinding
import com.example.appporrasjoaquin.db.entity.MascotaEntity

class MascotaAdapter(private var lista: List<MascotaEntity>) :
    RecyclerView.Adapter<MascotaAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemMascotasBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMascotasBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mascota = lista[position]
        holder.binding.tvItemCodigo.text = mascota.codigo
        holder.binding.tvItemNombre.text = mascota.nombre
        holder.binding.tvItemTiempo.text = mascota.tipo
        holder.binding.tvItemEdad.text = mascota.edad
    }

    override fun getItemCount() = lista.size
}