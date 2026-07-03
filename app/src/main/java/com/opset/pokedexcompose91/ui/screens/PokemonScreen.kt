package com.opset.pokedexcompose91.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.opset.pokedexcompose91.data.PokemonRepository
import com.opset.pokedexcompose91.ui.theme.PokedexCompose91Theme


/**
 * Project: PokedexCompose91
 * From: com.opset.pokedexcompose91.ui.theme
 * Created by: Ubyquit
 * On: 02/07/26
 * All rights reserved: 2026
 */

@Composable
fun PokemonScreen(){

    var indice by remember {
        mutableStateOf(0)
    }

    val pokemon = PokemonRepository.pokemones[indice]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "POKÉDEX",
            fontSize = 30.sp,
            fontWeight = FontWeight.Black,
            color = Color.Red,
            modifier = Modifier.padding(top = 75.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(pokemon.imagen),
            contentDescription = pokemon.nombre,
            modifier = Modifier.size(200.dp))

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = "Nombre",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = pokemon.nombre,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Tipo",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = pokemon.tipo,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Altura",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = pokemon.altura,
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Peso",
                fontWeight = FontWeight.Bold
            )
            Text(
                text = pokemon.peso,
                fontSize = 20.sp
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    if(indice > 0){
                        indice--
                    }
                },
                modifier = Modifier.width(125.dp).
                padding(top = 75.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text("Anterior")
            }
            Button(
                onClick = {
                    if(indice < PokemonRepository.pokemones.lastIndex){
                        indice++
                    }
                },
                modifier = Modifier.width(125.dp).
                padding(top = 75.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text("Siguiente")
            }

        }

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PokemonScreenPreview(){
    PokedexCompose91Theme{
        PokemonScreen()
    }
}