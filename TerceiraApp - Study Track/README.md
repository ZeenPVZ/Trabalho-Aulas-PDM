# TerceiraApp — Study Track

Aplicação Android para acompanhamento de sessões de estudo e gestão de tarefas de aprendizagem. Desenvolvida em Kotlin e Jetpack Compose com foco numa interface moderna, declarativa e responsiva.

## Funcionalidades

- Interface de utilizador moderna desenvolvida com Jetpack Compose e Material 3.
- Suporte para modo Edge-to-Edge no Android.
- Estrutura preparada para expansão de funcionalidades como temporizador Pomodoro, registo de matérias e estatísticas de estudo.

## Organização e conceitos

- `MainActivity.kt` configura o modo Edge-to-Edge e inicializa o tema Compose da aplicação.
- `StudyTrackTheme` em `ui/theme/Theme.kt` centraliza a gestão de cores, tipografia e estilos Material 3.
- Estrutura modular por pacotes (`ui/theme`), pronta para acomodar ViewModels, repositórios e ecras de navegação.

## Tecnologias

- **Kotlin**
- **Jetpack Compose**
- **Material 3**
- **AndroidX Core KTX & Activity Compose**
- **Gradle Version Catalogs (`libs.versions.toml`)**

## Executar

Abre esta pasta no Android Studio, sincroniza o Gradle e executa a configuração `app` num emulador ou dispositivo Android.
