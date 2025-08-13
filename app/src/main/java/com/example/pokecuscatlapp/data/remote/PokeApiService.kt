package com.example.pokecuscatlapp.data.remote
import com.example.pokecuscatlapp.domain.model.PokedexResponse
import retrofit2.http.GET

interface PokeApiService {
    @GET("pokedex/2")
    suspend fun getPokemonList(): PokedexResponse
}