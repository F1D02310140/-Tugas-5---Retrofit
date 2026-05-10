package com.syazwani.retrofit.network

import com.syazwani.retrofit.model.LoginResponse
import com.syazwani.retrofit.model.PasienResponse
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @POST("login")
    fun login(

        @Body body: Map<String, String>

    ): Call<LoginResponse>

    @GET("pasien")
    fun getPasien(

        @Header("Authorization")
        token: String

    ): Call<PasienResponse>
}