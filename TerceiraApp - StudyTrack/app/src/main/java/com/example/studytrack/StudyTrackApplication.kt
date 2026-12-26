package com.example.studytrack

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
// Classe Application da app. A anotação Hilt permite inicializar o contentor de dependências.
class StudyTrackApplication : Application()