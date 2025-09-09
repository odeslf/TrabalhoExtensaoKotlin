package com.example.agulhadigital

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var editTextQuantity: EditText
    private lateinit var editTextPrice: EditText
    private lateinit var textViewTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextQuantity = findViewById(R.id.edit_text_quantity)
        editTextPrice = findViewById(R.id.edit_text_price)
        textViewTotal = findViewById(R.id.text_view_total)
        val buttonSaveOrder: Button = findViewById(R.id.button_save_order)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateTotal()
            }
        }

        editTextQuantity.addTextChangedListener(textWatcher)
        editTextPrice.addTextChangedListener(textWatcher)

        buttonSaveOrder.setOnClickListener {
            saveOrder()
        }
    }

    private fun calculateTotal() {
        val quantityStr = editTextQuantity.text.toString()
        val priceStr = editTextPrice.text.toString()

        val quantity = quantityStr.toDoubleOrNull() ?: 0.0
        val price = priceStr.toDoubleOrNull() ?: 0.0

        val total = quantity * price

        textViewTotal.text = "Valor Total: R$ %.2f".format(total)
    }

    private fun saveOrder() {
        val clientName = findViewById<EditText>(R.id.edit_text_client_name).text.toString()
        val item = findViewById<EditText>(R.id.edit_text_item).text.toString()

        if (clientName.isBlank() || item.isBlank()) {
            Toast.makeText(this, "Por favor, preencha todos os campos!", Toast.LENGTH_SHORT).show()
            return
        }

        Toast.makeText(this, "Pedido de $clientName salvo com sucesso!", Toast.LENGTH_SHORT).show()
    }
}