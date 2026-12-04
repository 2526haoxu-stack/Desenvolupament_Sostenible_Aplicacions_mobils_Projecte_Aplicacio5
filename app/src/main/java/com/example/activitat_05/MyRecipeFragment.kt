package com.example.activitat_05

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.activitat_05.viewModels.RecetasViewModel

class MyRecipeFragment : Fragment(R.layout.fragment_my_recipe) {
    private val viewModel: RecetasViewModel by activityViewModels()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerViewMyRecipes)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)


        val adapter = Adapter(
            emptyList(),
            emptyList(),
            onItemClick = { receta ->
                Toast.makeText(requireContext(), receta.name, Toast.LENGTH_SHORT).show()
            },
            onItemFavClick = { receta ->
                viewModel.toggleFavorito(receta)
            },
            onEditClick = { },
            onDeleteClick = { receta ->
                viewModel.eliminar(receta)
            }

        )

        recyclerView.adapter = adapter

        viewModel.favs.observe(viewLifecycleOwner) { listaFavs ->
            adapter.updateList(listaFavs)
            adapter.updateListFavs((listaFavs))
        }

    }
}