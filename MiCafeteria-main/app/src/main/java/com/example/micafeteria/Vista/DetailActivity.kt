package com.example.micafeteria.Vista

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.micafeteria.R
import com.example.micafeteria.Modelo.VariedadCafe
import com.example.micafeteria.Presentador.DetailContract
import com.example.micafeteria.Presentador.DetailPresenter

class DetailActivity : AppCompatActivity(), DetailContract.View {

    private lateinit var presenter: DetailPresenter
    private lateinit var txtNombre: TextView
    private lateinit var txtDescripcion: TextView
    private lateinit var txtPrecio: TextView
    private lateinit var txtStock: TextView
    private lateinit var edtCantidad: EditText
    private lateinit var txtTotal: TextView
    private lateinit var txtError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitydetail)

        txtNombre = findViewById(R.id.txtNombre)
        txtDescripcion = findViewById(R.id.txtDescripcion)
        txtPrecio = findViewById(R.id.txtPrecio)
        txtStock = findViewById(R.id.txtStock)
        edtCantidad = findViewById(R.id.edtCantidad)
        txtTotal = findViewById(R.id.txtTotal)
        txtError = findViewById(R.id.txtError)

        presenter = DetailPresenter(this)

        val idCafe = intent.getIntExtra("ID_CAFE", -1)
        presenter.cargarDetalles(idCafe)

        edtCantidad.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presenter.calcularTotal(cantidad)
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun mostrarDetallesCafe(cafe: VariedadCafe) {
        txtNombre.text = cafe.nombre
        txtDescripcion.text = cafe.descripcion
        txtPrecio.text = "Precio: $${cafe.precio}"
        txtStock.text = "Stock disponible: ${cafe.stock}"
    }

    override fun mostrarTotal(total: String) {
        txtTotal.text = "Total a pagar: $total"
    }

    override fun mostrarError(mensaje: String) {
        txtError.text = mensaje
        txtError.visibility = TextView.VISIBLE
    }

    override fun ocultarError() {
        txtError.visibility = TextView.GONE
    }
}