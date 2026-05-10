package com.syazwani.retrofit.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.syazwani.retrofit.R
import com.syazwani.retrofit.model.Pasien

class PasienAdapter(
    private val listPasien: List<Pasien>
) : RecyclerView.Adapter<PasienAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvNama =
            itemView.findViewById<TextView>(R.id.tvNama)

        val tvTanggalLahir =
            itemView.findViewById<TextView>(R.id.tvTanggalLahir)

        val tvJenisKelamin =
            itemView.findViewById<TextView>(R.id.tvJenisKelamin)

        val tvAlamat =
            itemView.findViewById<TextView>(R.id.tvAlamat)

        val tvTelepon =
            itemView.findViewById<TextView>(R.id.tvTelepon)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_pasien,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val pasien =
            listPasien[position]

        holder.tvNama.text =
            pasien.nama

        holder.tvTanggalLahir.text =
            "Tanggal Lahir : ${pasien.tanggal_lahir}"

        holder.tvJenisKelamin.text =
            "Jenis Kelamin : ${pasien.jenis_kelamin}"

        holder.tvAlamat.text =
            "Alamat : ${pasien.alamat}"

        holder.tvTelepon.text =
            "No HP : ${pasien.no_telepon}"
    }

    override fun getItemCount(): Int {
        return listPasien.size
    }
}