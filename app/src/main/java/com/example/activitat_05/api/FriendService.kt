package com.example.activitat_05.api

import com.example.activitat_05.FriendItem
import com.example.activitat_05.FriendRequest
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Path

// Contrato con la API: define las peticiones que podemos hacer
interface FriendService {

    // GET http://92.5.110.31:3000/friends
    @GET("friends")
    suspend fun llistaAmics(): Response<List<FriendItem>>

    @GET("friends/{id}")
    suspend fun friendItemPerId(
        @Path("id") id: Int
    ): Response<List<FriendItem>>

    // GET http://92.5.110.31:3000/requests
    @GET("requests")
    suspend fun llistaSolicituds(): Response<List<FriendRequest>>

    @GET("requests/{id}")
    suspend fun solicitudPerId(
        @Path("id") id: Int
    ): Response<List<FriendRequest>>

    @DELETE("friends/{id}")
    suspend fun eliminarFriendPerId(
        @Path("id") id: Int
    ): Response<Unit>

    @DELETE("friends/{id}")
    suspend fun eliminarSolicitudPerId(
        @Path("id") id: Int
    ): Response<Unit>
}