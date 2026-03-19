package com.example.pocztaapi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostalCodeAdapter(private val postalCodeList: List<PostalCodeData>) : RecyclerView.Adapter<PostalCodeAdapter.PostalCodeViewHolder>() {
    class PostalCodeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val miejscowosc: TextView = itemView.findViewById(R.id.miejscowosc)
        val ulica: TextView = itemView.findViewById(R.id.ulica)
        val gmina: TextView = itemView.findViewById(R.id.gmina)
        val powiat: TextView = itemView.findViewById(R.id.powiat)
        val wojewodztwo: TextView = itemView.findViewById(R.id.wojewodztwo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostalCodeViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_postal_code, parent, false)
        return PostalCodeViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: PostalCodeViewHolder, position: Int) {
        val currentItem = postalCodeList[position]
        holder.miejscowosc.text = "Miejscowość: ${currentItem.miejscowosc}"
        holder.ulica.text = "Ulica: ${currentItem.ulica ?: "Brak danych"}"
        holder.gmina.text = "Gmina: ${currentItem.gmina}"
        holder.powiat.text = "Powiat: ${currentItem.powiat}"
        holder.wojewodztwo.text = "Województwo: ${currentItem.wojewodztwo}"
    }

    override fun getItemCount() = postalCodeList.size
}