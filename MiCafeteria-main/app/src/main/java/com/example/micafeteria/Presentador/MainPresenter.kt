package com.example.micafeteria.Presentador

import com.example.micafeteria.Modelo.CafeRepository


class MainPresenter(private val view: MainContract.View) : MainContract.Presenter {

    private val repository = CafeRepository()
    private val cafes = repository.obtenerVariedadesDeCafe()

    fun cargarCafes() {
        val nombres = cafes.map { it.nombre }
        view.mostrarNombresCafes(nombres)
    }

    fun verDetalles(posicionSeleccionada: Int) {
        val cafeSeleccionado = cafes[posicionSeleccionada]
        view.navegarADetalle(cafeSeleccionado.id)
    }
}


