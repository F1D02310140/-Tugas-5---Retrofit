package com.syazwani.retrofit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.syazwani.retrofit.model.LoginResponse
import com.syazwani.retrofit.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val etEmail =
            findViewById<EditText>(R.id.etEmail)

        val etPassword =
            findViewById<EditText>(R.id.etPassword)

        val btnLogin =
            findViewById<Button>(R.id.btnLogin)

        val progressBar =
            findViewById<ProgressBar>(R.id.progressBar)

        btnLogin.setOnClickListener {

            val email =
                etEmail.text.toString()

            val password =
                etPassword.text.toString()

            if (
                email.isEmpty() ||
                password.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Input tidak boleh kosong",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            progressBar.visibility =
                View.VISIBLE

            val body = mapOf(

                "email" to email,

                "password" to password
            )

            RetrofitClient.instance
                .login(body)

                .enqueue(object :
                    Callback<LoginResponse> {

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        progressBar.visibility =
                            View.GONE

                        if (
                            response.isSuccessful &&
                            response.body()?.success == true
                        ) {

                            val token =
                                response.body()
                                    ?.data
                                    ?.token

                            val username =
                                response.body()
                                    ?.data
                                    ?.user
                                    ?.name

                            Toast.makeText(
                                this@LoginActivity,
                                "Login berhasil",
                                Toast.LENGTH_SHORT
                            ).show()

                            val intent =
                                Intent(
                                    this@LoginActivity,
                                    PasienActivity::class.java
                                )

                            intent.putExtra(
                                "TOKEN",
                                token
                            )

                            intent.putExtra(
                                "USERNAME",
                                username
                            )

                            startActivity(intent)

                        } else {

                            Toast.makeText(
                                this@LoginActivity,
                                "Login gagal",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<LoginResponse>,
                        t: Throwable
                    ) {

                        progressBar.visibility =
                            View.GONE

                        Toast.makeText(
                            this@LoginActivity,
                            t.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
    }
}