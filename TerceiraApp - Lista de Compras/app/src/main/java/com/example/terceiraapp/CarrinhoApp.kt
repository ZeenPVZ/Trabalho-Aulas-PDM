package com.example.terceiraapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Classe Application base da aplicação anotada com @HiltAndroidApp,
 * necessária para inicializar a injeção de dependências do Dagger Hilt em todo o projeto.
 */
@HiltAndroidApp
class CarrinhoApp : Application()
