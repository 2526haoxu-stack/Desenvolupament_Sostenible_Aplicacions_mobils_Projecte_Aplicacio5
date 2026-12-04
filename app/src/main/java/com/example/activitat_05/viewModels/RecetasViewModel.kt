package com.example.activitat_05.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.activitat_05.DataSourceRecetas
import com.example.activitat_05.Receta

class RecetasViewModel : ViewModel() {
    private val tot = DataSourceRecetas.recetas.toMutableList()

    private var pais: String? = null
    private var vegan: Boolean? = null
    private var gluten: Boolean? = null
    private var input: String = ""

    private val _recetas = MutableLiveData<List<Receta>>(tot.toList())
    private val _favs = MutableLiveData<List<Receta>>(emptyList())

    val recetas: LiveData<List<Receta>> = _recetas
    val favs: LiveData<List<Receta>> = _favs

    fun setPais(pais: String?) { this.pais = pais; submit() }
    fun setVegan(vegan: Boolean?) { this.vegan = vegan; submit() }
    fun setGluten(gluten: Boolean?) { this.gluten = gluten; submit() }
    fun setInput(input: String) { this.input = input; submit() }
    fun afegir(r: Receta) { tot.add(r); submit() }
    fun eliminar(r: Receta) {
        tot.remove(r)
        _favs.value = _favs.value.orEmpty() - r
        submit()
    }

    fun toggleFavorito(receta: Receta) {
        val lista = _favs.value.orEmpty().toMutableList()
        if (receta in lista) {
            lista.remove(receta)
        } else {
            lista.add(receta)
        }
        _favs.value = lista
    }

    private fun submit() {
        _recetas.value = tot.filter { r ->
            (pais == null || r.country == pais) &&
            (vegan == null || r.vegan == vegan) &&
            (gluten == null || r.gluten == gluten) &&
            (input.isBlank() || r.name.contains(input, ignoreCase = true))
        }
    }




}