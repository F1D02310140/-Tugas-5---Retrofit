package com.syazwani.retrofit

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.syazwani.retrofit.adapter.PasienAdapter
import com.syazwani.retrofit.model.PasienResponse
import com.syazwani.retrofit.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PasienActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_pasien)

        val rvPasien =
            findViewById<RecyclerView>(R.id.rvPasien)

        val tvUser =
            findViewById<TextView>(R.id.tvUser)

        val token =
            intent.getStringExtra("TOKEN")

        val username =
            intent.getStringExtra("USERNAME")

        tvUser.text =
            "Halo, $username"

        rvPasien.layoutManager =
            LinearLayoutManager(this)

        if (token != null) {

            getDataPasien(
                rvPasien,
                token
            )
        }
    }

    private fun getDataPasien(
        recyclerView: RecyclerView,
        token: String
    ) {

        RetrofitClient.instance
            .getPasien("Bearer $token")

            .enqueue(object :
                Callback<PasienResponse> {

                override fun onResponse(
                    call: Call<PasienResponse>,
                    response: Response<PasienResponse>
                ) {

                    if (
                        response.isSuccessful &&
                        response.body()?.success == true
                    ) {

                        val pasienList =
                            response.body()?.data
                                ?: emptyList()

                        recyclerView.adapter =
                            PasienAdapter(pasienList)

                    } else {

                        Toast.makeText(
                            this@PasienActivity,
                            "Gagal mengambil data",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(
                    call: Call<PasienResponse>,
                    t: Throwable
                ) {

                    Toast.makeText(
                        this@PasienActivity,
                        t.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }
}