package com.example.pokecuscatlapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pokecuscatlapp.domain.model.PokemonEntry
import com.example.pokecuscatlapp.ui.theme.PokeCuscatlAppTheme
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokecuscatlapp.ui.list.PokemonListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PokeCuscatlAppTheme {
                val viewModel: PokemonListViewModel = viewModel()
                val pokemonList by viewModel.pokemonList.collectAsState()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PokemonList(
                        pokemonList = pokemonList,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PokemonList(pokemonList: List<PokemonEntry>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(pokemonList) { pokemon ->
            PokemonItem(pokemon)
        }
    }
}

@Composable
fun PokemonItem(pokemon: PokemonEntry) {
    Row(modifier = Modifier.padding(8.dp)) {
        Text(text = "${pokemon.entry_number}. ${pokemon.pokemon_species.name}")
    }
}