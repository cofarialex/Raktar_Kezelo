package com.example.raktarkezeloappp.view

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.raktarkezeloappp.R
import com.example.raktarkezeloappp.model.Product
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class MainActivity : AppCompatActivity() {

    private val db = Firebase.firestore
    private lateinit var recyclerView: RecyclerView
    private lateinit var totalCountTv: TextView
    private lateinit var totalValueTv: TextView
    private var fullProductList = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.productRecyclerView)
        totalCountTv = findViewById(R.id.totalCountTv)
        totalValueTv = findViewById(R.id.totalValueTv)
        val addProductFab = findViewById<FloatingActionButton>(R.id.addProductFab)
        val searchView = findViewById<SearchView>(R.id.searchView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        addProductFab.setOnClickListener {
            startActivity(Intent(this, EditProductActivity::class.java))
        }

        // ADATOK BEOLVASÁSA ÉS STATISZTIKA
        db.collection("products").addSnapshotListener { snapshots, e ->
            if (e != null || snapshots == null) return@addSnapshotListener

            fullProductList.clear()
            var totalItemsCount = 0
            var totalWarehouseValue = 0

            for (doc in snapshots) {
                val product = doc.toObject(Product::class.java)
                product.id = doc.id
                fullProductList.add(product)

                // Statisztika kalkuláció
                totalItemsCount += product.quantity
                totalWarehouseValue += (product.price * product.quantity)
            }

            // Statisztikai mezők frissítése
            totalCountTv.text = "$totalItemsCount db"
            totalValueTv.text = "$totalWarehouseValue Lei"

            // Lista megjelenítése
            updateRecyclerView(fullProductList)
        }

        // KERESÉS LOGIKA
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                val filteredList = if (newText.isNullOrEmpty()) {
                    fullProductList
                } else {
                    fullProductList.filter {
                        it.title.lowercase().contains(newText.lowercase())
                    }
                }
                updateRecyclerView(filteredList)
                return true
            }
        })
    }

    private fun updateRecyclerView(list: List<Product>) {
        recyclerView.adapter = ProductAdapter(list)
    }
}