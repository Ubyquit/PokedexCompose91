package com.opset.pokedexcompose91.data

import com.opset.pokedexcompose91.R
import com.opset.pokedexcompose91.model.Pokemon

/**
 * Project: PokedexCompose91
 * From: com.opset.pokedexcompose91.data
 * Created by: Ubyquit
 * On: 02/07/26
 * All rights reserved: 2026
 */

object PokemonRepository{
//    val bulbasaur = Pokemon(
//        nombre = "Bulbasaur",
//        tipo = "Planta / Veneno",
//        altura = "0.7 cm",
//        peso = "6.9 kg",
//        imagen = R.drawable.bulbasaur
//    )

    val pokemones = listOf(
        Pokemon(
            nombre = "Bulbasaur",
            tipo = "Planta / Veneno",
            altura = "0.7 cm",
            peso = "6.9 kg",
            imagen = R.drawable.bulbasaur
        ),
        Pokemon(
            nombre = "Ivysaur",
            tipo = "Planta / Veneno",
            altura = "1.0 m",
            peso = "13.0 kg",
            imagen = R.drawable.ivysaur
        ),
        Pokemon(
            nombre = "Venusaur",
            tipo = "Planta / Veneno",
            altura = "2.0 m",
            peso = "100.0 kg",
            imagen = R.drawable.venusaur
        )
    )
}