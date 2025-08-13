package com.example.pokecuscatlapp.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokecuscatlapp.data.remote.NetworkModule
import com.example.pokecuscatlapp.domain.model.PokemonEntry
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PokemonListViewModel : ViewModel() {
    private val _pokemonList = MutableStateFlow<List<PokemonEntry>>(emptyList())
    val pokemonList: StateFlow<List<PokemonEntry>> = _pokemonList

    init {
        fetchPokedex()
    }

    private fun fetchPokedex() {
        viewModelScope.launch {
            try {
                val response = NetworkModule.pokeApiService.getPokedex()
                _pokemonList.value = response.pokemon_entries
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}