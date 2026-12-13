package com.example.primeiraapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier


data class Habitos(
    val nome: String,
    val completado: Boolean = false
)

@Composable
fun HabitView(){
    var habitos by remember {
        mutableStateOf(
            listOf(
                Habitos("Ler 10 minutos"),
                Habitos("Limpar Casa"),
                Habitos("Beber Agua")
            )
        )
    }
    Scaffold { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Text("Habitos em Dia")
                habitos.forEachIndexed { index, habito ->
                    HabitRow(
                        habitos = habito,
                        onToggle = {
                            habitos = toggleHabit(habitos, index)

                        }
                    )
                }
            }
        }
    }

fun toggleHabit(habitos: List<Habitos>, index: Int): List<Habitos>{
    return habitos.mapIndexed { itemIndex, habitos ->
        if(itemIndex == index){
            habitos.copy(completado= !habitos.completado)
        }else{
            habitos
        }
    }
}
@Composable
fun HabitRow(
    habitos: Habitos,
    onToggle:() -> Unit
){
    Row {
        Text(habitos.nome)

        Button(onClick= onToggle){
            Text(if(habitos.completado)"Feito" else "Concluir")
        }
    }
}
