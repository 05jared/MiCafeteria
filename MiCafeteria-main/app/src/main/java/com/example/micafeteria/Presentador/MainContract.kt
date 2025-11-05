package com.example.micafeteria.Presentador

interface MainContract {

    interface View {
        fun mostrarNombresCafes(nombres: List<String>)
        fun navegarADetalle(idCafe: Int)
    }

    interface Presenter {
        fun cargarCafes()
        fun verDetalles(posicionSeleccionada: Int)
    }
}