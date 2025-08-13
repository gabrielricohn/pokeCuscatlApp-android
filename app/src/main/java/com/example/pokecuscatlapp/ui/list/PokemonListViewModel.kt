package com.example.pokecuscatlapp.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokecuscatlapp.data.remote.NetworkModule
import com.example.pokecuscatlapp.domain.model.Pokemon
import com.example.pokecuscatlapp.domain.model.PokemonEntry
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow

class PokemonListViewModel : ViewModel() {
    private val _pokemonList = MutableStateFlow<List<Pokemon>>(emptyList())
    val pokemonList: StateFlow<List<Pokemon>> = _pokemonList

    init {
        fetchPokemon()
    }

    private fun fetchPokemon() {
        viewModelScope.launch {
            try {
                val response = NetworkModule.pokeApiService.getPokemonList()
                val mappedList = response.pokemon_entries.mapIndexed { index, item ->
                    val id = index + 1
                    Pokemon(
                        id = id,
                        name = item.pokemon_species.name,
                        imageUrl = "https://img.pokemondb.net/artwork/${item.pokemon_species.name}.jpg"
                    )
                }
                _pokemonList.value = mappedList
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}