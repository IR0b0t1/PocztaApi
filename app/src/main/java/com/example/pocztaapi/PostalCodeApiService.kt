package com.example.pocztaapi

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface PostalCodeApiService {
    @GET("{postalCode}")
    fun getPostalCodeInfo(@Path("postalCode") postalCode: String): Call<List<PostalCodeData>>
}