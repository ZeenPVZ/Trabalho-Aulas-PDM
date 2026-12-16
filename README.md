# Trabalhos de PDM — Programação de Dispositivos Móveis

Repositório de aplicações Android desenvolvidas em Kotlin no âmbito da unidade curricular de Programação de Dispositivos Móveis. Cada pasta de aplicação é um projeto Gradle independente e pode ser aberta separadamente no Android Studio.

## Aplicações

| Projeto | Descrição | Documentação |
|---|---|---|
| `PrimeiraApp - Gestão de Hábitos` | Lista simples de hábitos com estado Compose e atualização imutável. | [README da PrimeiraApp](<PrimeiraApp - Gestão de Hábitos/README.md>) |
| `SegundaApp - RadarTech` | Leitor de notícias do Hacker News com OkHttp, navegação, favoritos e partilha. | [README da SegundaApp](<SegundaApp - RadarTech/README.md>) |
| `TerceiraApp - Lista de Compras` | Gestão de carrinhos e produtos com Firebase Authentication, Firestore e Hilt. | [README da TerceiraApp](<TerceiraApp - Lista de Compras/README.md>) |
| `QuartaApp - Clean Architecture` | Leitor de artigos organizado em Presentation, Domain e Data, com Hilt e estados tipados. | [README da QuartaApp](<QuartaApp - Clean Architecture/README.md>) |

## Percurso dos projetos

Os projetos praticam tópicos diferentes: estado e funções em Compose na PrimeiraApp; consumo de API e navegação na SegundaApp; autenticação, Firestore e Hilt na TerceiraApp; e separação por camadas e injeção de dependências na QuartaApp.

## Como executar uma aplicação

1. Instala e abre o Android Studio.
2. Clona este repositório:

   ```bash
   git clone https://github.com/ZeenPVZ/Trabalho-Aulas-PDM.git
   ```

3. Abre no Android Studio a pasta da aplicação que queres executar — não a raiz do repositório, porque cada aplicação tem a sua própria configuração Gradle.
4. Aguarda a sincronização do Gradle.
5. Executa a configuração `app` num emulador ou dispositivo Android.

A TerceiraApp também precisa de uma configuração Firebase válida; consulta o README dessa aplicação antes de a executar. As aplicações que consomem a API de notícias precisam de acesso à Internet.

## Tecnologias

Kotlin, Android Studio, Jetpack Compose, Material 3, Navigation Compose, ViewModel, StateFlow, OkHttp, Firebase Authentication, Cloud Firestore e Dagger Hilt, conforme o projeto.
