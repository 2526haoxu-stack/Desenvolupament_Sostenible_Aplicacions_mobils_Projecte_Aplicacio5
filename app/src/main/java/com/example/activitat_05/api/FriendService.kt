package com.example.activitat_05.api

import com.example.activitat_05.FriendItem
import com.example.activitat_05.FriendRequest
import retrofit2.Response
import retrofit2.http.GET

// Contrato con la API: define las peticiones que podemos hacer
interface FriendService {

    // GET http://92.5.110.31:3000/friends
    @GET("friends")
    suspend fun llistaAmics(): Response<List<FriendItem>>

    // GET http://92.5.110.31:3000/requests
    @GET("requests")
    suspend fun llistaSolicituds(): Response<List<FriendRequest>>
}