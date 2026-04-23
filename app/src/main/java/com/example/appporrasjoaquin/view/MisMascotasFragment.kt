package com.example.appporrasjoaquin.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appporrasjoaquin.R
import com.example.appporrasjoaquin.databinding.FragmentMisMascotasBinding
import com.example.appporrasjoaquin.db.AppDatabase
import com.example.appporrasjoaquin.view.adapter.MascotaAdapter

class MisMascotasFragment : Fragment(R.layout.fragment_mis_mascotas) {
    private lateinit var binding: FragmentMisMascotasBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentMisMascotasBinding.bind(view)

        Thread {
            val lista = AppDatabase.getDatabase(requireContext()).mascotaDao().obtenerMascotas()
            activity?.runOnUiThread {
                binding.rvMascotas.layoutManager = LinearLayoutManager(requireContext())
                binding.rvMascotas.adapter = MascotaAdapter(lista)
            }
        }.start()
    }
}