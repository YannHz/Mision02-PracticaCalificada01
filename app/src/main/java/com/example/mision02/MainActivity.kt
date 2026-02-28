package com.example.mision02

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: ReservasViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        viewModel = ViewModelProvider(this).get(ReservasViewModel::class.java)

        val tvCupos = findViewById<TextView>(R.id.tvCupos)
        val btnReservar = findViewById<Button>(R.id.btnReservar)

        btnReservar.setOnClickListener {
            viewModel.reservar()
        }
        viewModel.cupos.observe(this) { cantidad ->
            tvCupos.text = "Cupos disponibles: $cantidad"
        }
        viewModel.mensaje.observe(this) { msj ->
            if (msj == "Agotado") {
                tvCupos.text = msj
            }
        }
        viewModel.botonHabilitado.observe(this) { habilitado ->
            btnReservar.isEnabled = habilitado
        }
    }
}