package com.example.micafeteria.Presentador

import com.example.micafeteria.Modelo.VariedadCafe

interface DetailContract {
    interface View {
        fun mostrarDetallesCafe(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface Presenter {
        fun cargarDetalles(idCafe: Int)
        fun calcularTotal(cantidad: Int)
    }
}