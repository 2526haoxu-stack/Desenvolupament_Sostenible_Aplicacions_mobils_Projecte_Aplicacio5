package com.example.activitat_05
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class ViewHolder(
    itemView: View,
    private val onItemClick: (Receta) -> Unit,
    private val onFavItemClick: (Receta) -> Unit,
    private val onEditClick: (Receta) -> Unit,
    private val onDeleteClick: (Receta) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    private val ivItemImage: ImageView =
        itemView.findViewById(R.id.itemImage)
    private val tvItemName: TextView =
        itemView.findViewById(R.id.itemName)
    private val btnItemFav: ImageButton =
        itemView.findViewById(R.id.enFavorit)
    private val btItemOpen: ImageButton =
        itemView.findViewById(R.id.itemOpen)

    fun mostrarReceta(receta: Receta, esFav: Boolean) {
        ivItemImage.setImageResource(receta.image)

        tvItemName.text = receta.name

        btnItemFav.setImageResource(if (esFav) R.drawable.favorite_selected else R.drawable.favorite)
        btnItemFav.setOnClickListener { onFavItemClick(receta) }

        btItemOpen.setOnClickListener { onItemClick(receta) }

        itemView.setOnLongClickListener { view ->
            val popUp = PopupMenu(view.context, view)
            popUp.menuInflater.inflate(R.menu.menu_item_receta, popUp.menu)
            popUp.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.mod -> { onEditClick(receta); true }
                    R.id.del -> { onDeleteClick(receta); true }
                    else -> false
                }
            }
            popUp.show()
            true
        }
    }
}
