package com.example.studytrack.domain

import java.util.Calendar

// Calcula a meia-noite de segunda-feira da semana atual no fuso horário local.
fun currentWeekStartMillis(): Long {
    val calendar = Calendar.getInstance()

    // Calcula quantos dias passaram desde segunda-feira.
    val daysSinceMonday =
        (calendar.get(Calendar.DAY_OF_WEEK) + 5) % 7

    calendar.add(Calendar.DAY_OF_YEAR, -daysSinceMonday)

    // Define o início da semana às 00:00.
    calendar.set(Calendar.HOUR_OF_DAY, 0)
    calendar.set(Calendar.MINUTE, 0)
    calendar.set(Calendar.SECOND, 0)
    calendar.set(Calendar.MILLISECOND, 0)

    return calendar.timeInMillis
}
// Calcula o início da semana seguinte, respeitando o calendário local.
fun nextWeekStartMillis(weekStartMillis: Long): Long {
    return Calendar.getInstance().apply {
        timeInMillis = weekStartMillis
        add(Calendar.DAY_OF_YEAR, 7)
    }.timeInMillis
}