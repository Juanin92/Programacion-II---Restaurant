package cl.juanClaveria.restaurant

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import cl.juanClaveria.restaurant.model.CuentaMesa
import cl.juanClaveria.restaurant.model.ItemMenu
import cl.juanClaveria.restaurant.model.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvMontoComida: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvMontoTotal: TextView
    private lateinit var swPropina: SwitchCompat

    private lateinit var pastel: ItemMenu
    private lateinit var cazuela: ItemMenu
    private lateinit var cuentaMesa: CuentaMesa

    private val formatoPesos = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastelChoclo)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvMontoComida = findViewById(R.id.tvMontoComida)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvMontoTotal = findViewById(R.id.tvMontoTotal)
        swPropina = findViewById(R.id.swPropina)

        pastel = ItemMenu("Pastel de Choclo", "12000")
        cazuela = ItemMenu("Cazuela", "10000")
        cuentaMesa = CuentaMesa(1)
        cuentaMesa.aceptaPropina = swPropina.isChecked

        etCantidadPastel.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarCuenta()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        etCantidadCazuela.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarCuenta()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarCuenta()
        }
    }

    private fun actualizarCuenta(){
        val cantidadPastel = etCantidadPastel.text.toString().toIntOrNull() ?: 0
        val cantidadCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0

        val itemPastel = ItemMesa(pastel, cantidadPastel)
        val itemCazuela = ItemMesa(cazuela, cantidadCazuela)

        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)

        tvSubtotalPastel.text = formatoPesos.format(itemPastel.calcularSubtotal())
        tvSubtotalCazuela.text = formatoPesos.format(itemCazuela.calcularSubtotal())

        tvMontoComida.text = formatoPesos.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoPesos.format(cuentaMesa.calcularPropina())
        tvMontoTotal.text = formatoPesos.format(cuentaMesa.calcularTotalConPropina())
    }
}