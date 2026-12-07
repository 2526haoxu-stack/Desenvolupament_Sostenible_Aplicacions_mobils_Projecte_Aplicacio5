package com.example.activitat_05

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class Adapter(
    private var recetas: List<Receta>,
    private var favs: List<Receta>,
    private val onItemClick: (Receta) -> Unit,
    private val onItemFavClick: (Receta) -> Unit,
    private val onEditClick: (Receta) -> Unit,
    private val onDeleteClick: (Receta) -> Unit

) : RecyclerView.Adapter<ViewHolder>() {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item, parent, false)
        return ViewHolder(view, onItemClick, onItemFavClick, onEditClick, onDeleteClick)
    }

    //override fun getItemCount(): Int { return recetas.size }
    override fun getItemCount() = recetas.size      //MEJOR

    override fun onBindViewHolder( //Muestra la receta escogida
        holder: ViewHolder,
        ind: Int
    ) {
        val receta = recetas[ind]
        holder.mostrarReceta(receta, receta in favs)
    }

    // Actualiza la lista mostrada en el RecyclerView
    fun updateList(newList: List<Receta>) {
        recetas = newList
        notifyDataSetChanged()
    }

    fun updateListFavs(newList: List<Receta>) {
        favs = newList
        notifyDataSetChanged()
    }
}