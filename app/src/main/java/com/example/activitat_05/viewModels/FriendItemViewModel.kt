package com.example.activitat_05.viewModels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.activitat_05.DataSourceFriend
import com.example.activitat_05.DataSourceFriendRequest
import com.example.activitat_05.api.FriendAPI
import com.example.activitat_05.FriendItem
import com.example.activitat_05.FriendRequest
import kotlinx.coroutines.launch
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

class FriendItemViewModel : ViewModel() {
    // Lista mutable que gestiona el ViewModel
    val friendsList: MutableList<FriendItem> = DataSourceFriend.friends
    val requestsList: MutableList<FriendRequest> = DataSourceFriendRequest.requests

    // LiveData que avisa a la Activity cuando llegan los amigos de la API
    private val _friends = MutableLiveData<List<FriendItem>>()
    val friends: LiveData<List<FriendItem>> = _friends

    // LiveData que avisa a la Activity cuando llegan las solicitudes de la API
    private val _solicitudes = MutableLiveData<List<FriendRequest>>()
    val solicitudes: LiveData<List<FriendRequest>> = _solicitudes

    // LiveData para mostrar errores en la Activity
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    init {
        cargarAmigos()
        cargarSolicitudes()
    }

    // Pide la lista de amigos a la API con Retrofit
    fun cargarAmigos() {
        viewModelScope.launch {
            try {
                val response = FriendAPI.API().llistaAmics()

                if (response.isSuccessful) {
                    val amigos = response.body() ?: emptyList()
                    friendsList.clear()
                    friendsList.addAll(amigos)
                    _friends.value = friendsList
                } else {
                    Log.e("API", "Error HTTP: ${response.code()}")
                    _error.value = "Error del servidor: ${response.code()}"
                }
            } catch (e: CancellationException) {
                throw e                                 // Dejamos que la cancelación siga su curso
            } catch (e: IOException) {
                Log.e("API", "Error de conexión", e)
                _error.value = "No se ha podido conectar con el servidor"
            } catch (e: Exception) {
                Log.e("API", "Error inesperado", e)     // Por ejemplo, un JSON mal formado
                _error.value = "Error inesperado"
            }
        }
    }

    // Pide la lista de solicitudes de amistad a la API con Retrofit
    fun cargarSolicitudes() {
        viewModelScope.launch {
            try {
                val response = FriendAPI.API().llistaSolicituds()

                if (response.isSuccessful) {
                    val solicitudes = response.body() ?: emptyList()
                    requestsList.clear()
                    requestsList.addAll(solicitudes)
                    _solicitudes.value = requestsList
                } else {
                    Log.e("API", "Error HTTP: ${response.code()}")
                    _error.value = "Error del servidor: ${response.code()}"
                }
            } catch (e: CancellationException) {
                throw e                                 // Dejamos que la cancelación siga su curso
            } catch (e: IOException) {
                Log.e("API", "Error de conexión", e)
                _error.value = "No se ha podido conectar con el servidor"
            } catch (e: Exception) {
                Log.e("API", "Error inesperado", e)     // Por ejemplo, un JSON mal formado
                _error.value = "Error inesperado"
            }
        }
    }

    // Lógica de filtrado por nombre (name) o nombre de usuario (userName)
    fun filterFriends(query: String?): List<FriendItem> {
        if (query.isNullOrBlank()) return friendsList

        val lowerQuery = query.lowercase().trim()
        return friendsList.filter { friend ->
            friend.name.lowercase().contains(lowerQuery) || friend.userName.lowercase().contains(lowerQuery)
        }
    }

    // Elimina amigo de la lista de amigos si existe y devuelve la posicíón
    fun removeFriend(friend : FriendItem) : Int {
        val index = friendsList.indexOf(friend)
        if (index != -1) friendsList.removeAt(index) //
        return index // Devuelve la posición del elemento
    }

    // Acepta una solicitud y lo añade dentro de la lista de amigos
    fun aceptarSolicitud(request: FriendRequest) : Pair<Int, Int> {
        val requestIndex = requestsList.indexOf(request)
        if (requestIndex != -1) {
            requestsList.removeAt(requestIndex)
            val nuevoAmigo = FriendItem(request.id, request.name, request.userName)
            friendsList.add(nuevoAmigo)
            val friendInsertIndex = friendsList.size-1
            return Pair(requestIndex, friendInsertIndex)
        }
        return Pair(-1, -1)
    }

    // Rechaza una solicitud y lo elimina de la lista de solicitudes
    fun rechazarSolicitud(request: FriendRequest) : Int {
        val requestIndex = requestsList.indexOf(request)
        if (requestIndex != -1) requestsList.removeAt(requestIndex)
        return requestIndex
    }
}