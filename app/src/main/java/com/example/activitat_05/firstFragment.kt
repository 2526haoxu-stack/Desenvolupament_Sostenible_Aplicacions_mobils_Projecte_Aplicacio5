package com.example.activitat_05

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.widget.SearchView // Search
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.transition.TransitionManager
import com.google.android.material.chip.ChipGroup
import androidx.core.view.isVisible
import androidx.fragment.app.activityViewModels
import com.example.activitat_05.viewModels.RecetasViewModel

class firstFragment : Fragment(R.layout.fragment_first) {
    private val viewModel: RecetasViewModel by activityViewModels()
    private lateinit var chipGroupPais: ChipGroup
    private lateinit var chipGroupTipus: ChipGroup
    private lateinit var chipGroupGluten: ChipGroup

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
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

        // OBserva la llista filtrada amb el viewModels
        viewModel.recetas.observe(viewLifecycleOwner) { adapter.updateList(it) }
        viewModel.favs.observe(viewLifecycleOwner) { adapter.updateListFavs(it) }

        // Configuración del SearchView --> Start
        val searchView = view.findViewById<SearchView>(R.id.fFragmentSearch)
        searchView.setOnQueryTextListener(object: SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setInput(newText.orEmpty())
                return true
            }
        })
        // CDS --> End

        val filterIcon = view.findViewById<ImageView>(R.id.fFragmentFilter)
        val filterPanel = view.findViewById<View>(R.id.filterPanel)
        val container = view.findViewById<ViewGroup>(R.id.filterPanel).parent as ViewGroup

        chipGroupPais = view.findViewById(R.id.chipGrupoPais)
        chipGroupTipus = view.findViewById(R.id.chipGroupTipus)
        chipGroupGluten = view.findViewById(R.id.chipGroupGluten)

        // Mostrar / ocultar con animación
        filterIcon.setOnClickListener {
            TransitionManager.beginDelayedTransition(container)
            filterPanel.visibility =
                if (filterPanel.isVisible) View.GONE else View.VISIBLE
        }

        view.findViewById<View>(R.id.btnAplicar).setOnClickListener {
            viewModel.setPais(
                when (chipGroupPais.checkedChipId) {
                    R.id.chipJaponesa -> "Japonesa"
                    R.id.chipEspañola -> "Española"
                    R.id.chipItaliana -> "Italiana"
                    R.id.chipUcraniana -> "Ucraniana"
                    R.id.chipGriega -> "Griega"
                    R.id.chipArmenia -> "Armenia"
                    else -> null
                }
            )
            viewModel.setVegan(
                when (chipGroupTipus.checkedChipId) {
                    R.id.chipVegetal -> true
                    R.id.chipAnimal -> false
                    else -> null
                }
            )

            viewModel.setGluten(
                when (chipGroupGluten.checkedChipId) {
                    R.id.chipConGluten -> true
                    R.id.chipSinGluten -> false
                    else -> null
                }
            )

            TransitionManager.beginDelayedTransition(container)
            filterPanel.visibility = View.GONE
        }

        view.findViewById<View>(R.id.btnLimpiar).setOnClickListener {
            chipGroupGluten.check(R.id.chipGlutenTodos)
            chipGroupTipus.check(R.id.chipTipoTodos)
            chipGroupPais.check(R.id.chipTodosPaises)
            viewModel.setPais(null)
            viewModel.setVegan(null)
            viewModel.setGluten(null)
        }
    }
}