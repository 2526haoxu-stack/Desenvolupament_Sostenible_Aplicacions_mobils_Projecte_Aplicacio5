package com.example.activitat_05.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.activitat_05.Receta

class FavRecetasViewModel : ViewModel() {
    private val _favs = MutableLiveData<List<Receta>>(emptyList())
    val favs: LiveData<List<Receta>> = _favs

    fun toggleFavorits(receta: Receta) {
        val list = _favs.value.orEmpty()
        _favs.value = if (receta in list) list - receta else list + receta
    }


}