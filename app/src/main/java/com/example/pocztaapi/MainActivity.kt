package com.example.pocztaapi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    private lateinit var editTextPostalCode: EditText
    private lateinit var buttonSearch: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PostalCodeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextPostalCode = findViewById(R.id.textInputEditText)
        buttonSearch = findViewById(R.id.button3)
        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = PostalCodeAdapter(emptyList())
        recyclerView.adapter = adapter

        buttonSearch.setOnClickListener {
            val postalCode = editTextPostalCode.text.toString().trim()
            if (isValidPostalCode(postalCode)) {
                fetchPostalCodeInfo(postalCode)
            } else {
                Toast.makeText(this, "Nieprawidłowy format kodu pocztowego", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
    private fun isValidPostalCode(postalCode: String): Boolean {
        val regex = Regex("^\\d{2}-\\d{3}$")
        return postalCode.matches(regex)
    }

    private fun fetchPostalCodeInfo(postalCode: String) {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://kodpocztowy.intami.pl/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(PostalCodeApiService::class.java)
        val call = service.getPostalCodeInfo(postalCode)

        call.enqueue(object : Callback<List<PostalCodeData>> {
            override fun onResponse(call: Call<List<PostalCodeData>>, response: Response<List<PostalCodeData>>) {
                if (response.isSuccessful) {
                    val postalCodeData = response.body()
                    if (postalCodeData != null && postalCodeData.isNotEmpty()) {
                        adapter = PostalCodeAdapter(postalCodeData)
                        recyclerView.adapter = adapter
                    } else {
                        Toast.makeText(this@MainActivity, "Kod pocztowy nie został znaleziony", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Błąd połączenia", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<PostalCodeData>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Brak dostępu do internetu", Toast.LENGTH_SHORT).show()
            }
        })
    }
}