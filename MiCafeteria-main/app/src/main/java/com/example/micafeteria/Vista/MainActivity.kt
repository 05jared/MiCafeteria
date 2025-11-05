package com.example.micafeteria.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.micafeteria.R
import com.example.micafeteria.Presentador.MainContract
import com.example.micafeteria.Presentador.MainPresenter


class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var spinner: Spinner
    private lateinit var btnVerDetalles: Button
    private lateinit var presenter: MainPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinnerCafes)
        btnVerDetalles = findViewById(R.id.btnVerDetalles)

        presenter = MainPresenter(this)
        presenter.cargarCafes()

        btnVerDetalles.setOnClickListener {
            presenter.verDetalles(spinner.selectedItemPosition)
        }
    }

    override fun mostrarNombresCafes(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    override fun navegarADetalle(idCafe: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("ID_CAFE", idCafe)
        startActivity(intent)
    }
}