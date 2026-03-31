package com.example.raktarkezeloappp.view

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.raktarkezeloappp.R
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class EditProductActivity : AppCompatActivity() {

    private val db = Firebase.firestore
    private var productId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_product)

        val editTitle = findViewById<EditText>(R.id.editTitle)
        val editPrice = findViewById<EditText>(R.id.editPrice)
        val editQuantity = findViewById<EditText>(R.id.editQuantity)
        val editCategory = findViewById<EditText>(R.id.editCategory)
        val saveBtn = findViewById<Button>(R.id.saveBtn)
        val deleteBtn = findViewById<Button>(R.id.deleteBtn)

        productId = intent.getStringExtra("PRODUCT_ID")

        // Adatok betöltése a mezőkbe, ha szerkesztésről van szó
        if (productId != null) {
            editTitle.setText(intent.getStringExtra("PRODUCT_TITLE"))
            editPrice.setText(intent.getIntExtra("PRODUCT_PRICE", 0).toString())
            editQuantity.setText(intent.getIntExtra("PRODUCT_QUANTITY", 0).toString())
            editCategory.setText(intent.getStringExtra("PRODUCT_CATEGORY"))
            deleteBtn.visibility = View.VISIBLE
        }

        saveBtn.setOnClickListener {
            val title = editTitle.text.toString()
            val price = editPrice.text.toString().toIntOrNull() ?: 0
            val quantity = editQuantity.text.toString().toIntOrNull() ?: 0
            val category = editCategory.text.toString()

            if (title.isEmpty()) {
                Toast.makeText(this, "A név kitöltése kötelező!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Map összeállítása (csak azokat a mezőket tartalmazza, amiket az Android app kezel)
            val productMap = hashMapOf(
                "title" to title,
                "price" to price,
                "quantity" to quantity,
                "category" to category
            )

            if (productId == null) {
                // ÚJ TERMÉK: Itt adunk hozzá egy üres imageUrl-t az új dokumentumhoz
                productMap["imageUrl"] = ""
                db.collection("products").add(productMap).addOnSuccessListener {
                    Toast.makeText(this, "Termék mentve!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } else {
                // SZERKESZTÉS: .update()-et használunk .set() helyett!
                // Ez CSAK a fenti 4 mezőt írja át, a Firebase-ben lévő imageUrl érintetlen marad!
                db.collection("products").document(productId!!).update(productMap as Map<String, Any>)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Sikeres frissítés!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Hiba a frissítéskor!", Toast.LENGTH_SHORT).show()
                    }
            }
        }

        deleteBtn.setOnClickListener {
            productId?.let { id ->
                db.collection("products").document(id).delete().addOnSuccessListener {
                    Toast.makeText(this, "Törölve!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}