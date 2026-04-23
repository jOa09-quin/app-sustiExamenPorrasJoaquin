package com.example.appporrasjoaquin.view

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appporrasjoaquin.R
import com.example.appporrasjoaquin.databinding.FragmentApiBinding
import com.example.appporrasjoaquin.retrofit.response.ProductoResponse
import com.example.appporrasjoaquin.retrofit.util.RetrofitClient
import com.example.appporrasjoaquin.view.adapter.ProductoAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ApiFragment : Fragment(R.layout.fragment_api) {
    private lateinit var binding: FragmentApiBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentApiBinding.bind(view)

        RetrofitClient.instance.obtenerProductos().enqueue(object : Callback<List<ProductoResponse>> {
            override fun onResponse(call: Call<List<ProductoResponse>>, response: Response<List<ProductoResponse>>) {
                if (response.isSuccessful) {
                    val lista = response.body() ?: emptyList()
                    binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
                    binding.rvProductos.adapter = ProductoAdapter(lista)
                }
            }
            override fun onFailure(call: Call<List<ProductoResponse>>, t: Throwable) {
                Toast.makeText(requireContext(), "Error API", Toast.LENGTH_SHORT).show()
            }
        })
    }
}