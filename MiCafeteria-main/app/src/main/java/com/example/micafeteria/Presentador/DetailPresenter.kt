package com.example.micafeteria.Presentador
import com.example.micafeteria.Modelo.CafeRepository
class DetailPresenter(private val view: DetailContract.View) : DetailContract.Presenter {

    private val repository = CafeRepository()
    private var cafeActual = repository.obtenerVariedadesDeCafe().first()

    override fun cargarDetalles(idCafe: Int) {
        val cafe = repository.obtenerCafePorId(idCafe)
        if (cafe != null) {
            cafeActual = cafe
            view.mostrarDetallesCafe(cafe)
        }
    }

    override fun calcularTotal(cantidad: Int) {
        if (cantidad > cafeActual.stock) {
            view.mostrarError("Stock insuficiente. Máximo: ${cafeActual.stock}")
            view.mostrarTotal("$0.00")
        } else {
            val total = cantidad * cafeActual.precio
            view.ocultarError()
            view.mostrarTotal(String.format("$%.2f", total))
        }
    }
}