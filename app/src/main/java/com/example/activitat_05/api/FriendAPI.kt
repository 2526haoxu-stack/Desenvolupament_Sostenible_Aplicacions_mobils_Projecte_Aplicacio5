package com.example.activitat_05.api

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Singleton: una sola instancia de Retrofit para toda la app
class FriendAPI {
    companion object {
        private var mFriendAPI: FriendService? = null

        @Synchronized
        fun API(): FriendService {
            if (mFriendAPI == null) {

                val gsondateformat = GsonBuilder()
                    .setDateFormat("yyyy-MM-dd'T'HH:mm:ss")
                    .create()

                mFriendAPI = Retrofit.Builder()
                    .addConverterFactory(GsonConverterFactory.create(gsondateformat))
                    .baseUrl("http://92.5.110.31:3000/")
                    .build()
                    .create(FriendService::class.java)
            }
            return mFriendAPI!!
        }
    }
}