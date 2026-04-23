package com.example.appporrasjoaquin.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.appporrasjoaquin.R
import com.example.appporrasjoaquin.db.AppDatabase
import com.example.appporrasjoaquin.db.entity.MascotaEntity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val etCodigo = findViewById<EditText>(R.id.etCodigo)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etTipo = findViewById<EditText>(R.id.etTipo)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)


        btnGuardar.setOnClickListener {
            val cod = etCodigo.text.toString()
            val nom = etNombre.text.toString()
            val tip = etTipo.text.toString()
            val eda = etEdad.text.toString()


            if (cod.isNotEmpty() && nom.isNotEmpty()) {
                val mascota = MascotaEntity(codigo = cod, nombre = nom, tipo = tip, edad = eda)

                Thread {

                    AppDatabase.getDatabase(this).mascotaDao().guardarMascota(mascota)


                    runOnUiThread {
                        Toast.makeText(this, "Mascota guardada con éxito", Toast.LENGTH_SHORT).show()
                        etCodigo.setText("")
                        etNombre.setText("")
                        etTipo.setText("")
                        etEdad.setText("")
                    }
                }.start()
            } else {
                Toast.makeText(this, "Por favor, complete los campos obligatorios", Toast.LENGTH_SHORT).show()
            }
        }


        btnIngresar.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}