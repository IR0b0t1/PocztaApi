package com.example.pocztaapi

data class PostalCodeData(
    val miejscowosc: String,
    val ulica: String?,
    val gmina: String,
    val powiat: String,
    val wojewodztwo: String
)
