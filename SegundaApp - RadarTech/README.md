# SegundaApp — Radar Tech

Aplicação Android de notícias de tecnologia, desenvolvida em Kotlin e Jetpack Compose. Obtém artigos da API Algolia do Hacker News e permite consultar listas e detalhes.

## Funcionalidades

- Lista artigos recebidos da API, com separadores para Destaques, Tecnologia e Ciências.
- Abre um ecrã de detalhe para um artigo selecionado.
- Permite marcar artigos como favoritos durante a sessão.
- Partilha o título e o endereço do artigo através das opções de partilha do Android.
- Apresenta estados de carregamento, erro, lista vazia e sucesso, com opção para tentar novamente.

## Organização e conceitos

- `ArticleView.kt` e `ArticleDetailView.kt` contêm os ecrãs Compose.
- `AppNavigation.kt` define as rotas, o `Scaffold`, a barra superior e a navegação inferior.
- `ArticlesViewModel.kt` publica o estado da interface através de `StateFlow` e coordena o carregamento e os favoritos.
- `ArticleRepository.kt` centraliza o pedido OkHttp, a leitura do JSON e a conversão para o modelo `Article`.

## Benefícios e estado da arquitetura

- A interface observa o estado do ViewModel em vez de executar pedidos HTTP diretamente.
- A lógica de rede está concentrada no repositório, mantendo os ecrãs mais simples.
- O ViewModel cria diretamente a implementação concreta `ArticleRepository`, e o pedido HTTP e o parse JSON continuam juntos no repositório. Portanto, esta app demonstra MVVM e separação inicial de responsabilidades, mas ainda não tem Data Source separado nem a injeção por interface usada numa Clean Architecture completa.
- Os favoritos ficam apenas em memória e não são guardados entre execuções.

## Tecnologias

Kotlin, Jetpack Compose, Material 3, Navigation Compose, ViewModel, StateFlow e OkHttp.

## Executar

Abre esta pasta no Android Studio, sincroniza o Gradle e executa a configuração `app` num emulador ou dispositivo Android. A aplicação precisa de acesso à Internet para carregar artigos.
