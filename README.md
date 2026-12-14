# Trabalho de PDM (Programação para Dispositivos Móveis)

Repositório de trabalhos práticos desenvolvidos no âmbito da unidade curricular de **Programação para Dispositivos Móveis (PDM)**. O repositório encontra-se organizado em pastas separadas para cada aplicação desenvolvida.

---

## 📂 Estrutura do Repositório

- **`PrimeiraApp - Gestão de Hábitos/`**: Primeira aplicação Android desenvolvida (Gestão e Acompanhamento de Hábitos).
- **`SegundaApp - RadarTech/`**: Segunda aplicação Android desenvolvida (**Radar Tech** - Leitor de Notícias e Artigos de Tecnologia integrado com a API pública do Hacker News).
- **`TerceiraApp - Lista de Compras/`**: Terceira aplicação Android desenvolvida (**Lista de Compras** - Gestão de listas de compras com Autenticação Firebase, Firestore e Dagger Hilt).

---

## 🏃‍♂️ Primeira App: Gestão de Hábitos (`PrimeiraApp - Gestão de Hábitos`)

Aplicação desenvolvida em **Kotlin** e **Jetpack Compose** focada no rastreio e gestão de hábitos diários.

### 🚀 Funcionalidades Principais
- **Lista de Hábitos Diários**: Exibição de hábitos pré-definidos (ex: *Ler 10 minutos*, *Limpar Casa*, *Beber Água*).
- **Interação Reativa**: Possibilidade de marcar/desmarcar hábitos como concluídos em tempo real.
- **Gestão de Estado com Compose (`remember` & `mutableStateOf`)**: Atualização dinâmica da interface de utilizador à medida que o estado dos hábitos muda.
- **Componentes Material 3**: Utilização de `Scaffold`, `Row`, `Button` e tipografia moderna.

### 🛠️ Tecnologias Utilizadas
- **Linguagem**: Kotlin
- **UI Toolkit**: Jetpack Compose & Material 3
- **Gestão de Estado**: State hoisting e imutabilidade em Kotlin

---

## 📱 Segunda App: Radar Tech (`SegundaApp - RadarTech`)

Aplicação desenvolvida em **Kotlin** e **Jetpack Compose** que consome notícias de tecnologia em tempo real com arquitetura moderna e rica em funcionalidades.

### 🚀 Funcionalidades Principais
- **Listagem de Artigos em Tempo Real**: Consumo da API pública da Algolia (Hacker News) através de `OkHttp` com suporte a consultas customizadas por categoria.
- **Navegação por Abas (Tabs)**: Filtragem de conteúdos através de uma barra inferior (`NavigationBar`) com abas para *Destaques*, *Tecnologia* e *Ciências*.
- **Gestão de Favoritos (Bookmarks)**: Sistema de salvamento de artigos favoritos (`toggleBookmark`) gerido no estado da aplicação (`ArticlesUiState`).
- **Partilha de Notícias**: Capacidade de partilhar o título e o link de qualquer artigo diretamente a partir do ecrã de detalhes através de `Intent.ACTION_SEND`.
- **Gestão de Estado Robusta (`ViewModel` & `StateFlow`)**:
  - Estado de carregamento (`isLoading`).
  - Tratamento de erros com opção de repetição (`errorMessage` e botão *Tente Novamente*).
  - Estados vazios e de sucesso.
- **Navegação com Jetpack Navigation (`AppNavigation`)**:
  - Transição fluida entre a lista de artigos (`ArticleListView`) e o ecrã de detalhes (`ArticleDetailView`).
  - Passagem de argumentos por rota (`articleIndex`).
- **Barra de Topo Adaptativa (`Scaffold` & `TopAppBar`)**:
  - Título dinâmico ("Radar Tech" na lista e "Notícia" nos detalhes).
  - Botão de voltar integrado na barra de navegação para ecrãs secundários.
  - Ações contextuais de partilha e favoritos no ecrã de detalhe.

### 🛠️ Tecnologias e Bibliotecas Utilizadas
- **Linguagem**: Kotlin
- **UI Toolkit**: Jetpack Compose & Material 3
- **Arquitetura**: MVVM (Model-View-ViewModel) com Coroutines, `StateFlow` e `LaunchedEffect`
- **Navegação**: Jetpack Navigation Compose (`2.10.2`)
- **Networking**: OkHttp (`5.5.1`) com suporte a `HttpUrl` builders para requisições HTTP em background

---

## 🛒 Terceira App: Lista de Compras (`TerceiraApp - Lista de Compras`)

Aplicação Android desenvolvida em **Kotlin** e **Jetpack Compose** para gestão de listas de compras inteligentes, integrada com **Firebase** e arquitetura modular com **Hilt**.

### 🚀 Funcionalidades Principais
- **Autenticação Firebase**: Sistema completo de login e registo de utilizadores com email e password (`LoginRepository` & `AuthRepository`).
- **Base de Dados em Tempo Real (Cloud Firestore)**: Sincronização e armazenamento de dados na nuvem com `FirebaseFirestore`.
- **Injeção de Dependências com Hilt**: Configuração modular de dependências (`AppModule`) com `@HiltAndroidApp` e `@InstallIn(SingletonComponent::class)`.
- **Gestão de Estado Reativa**: Utilização de Coroutines, Flows e `ResultWrapper` para tratamento de estados (`Loading`, `Success`, `Error`).
- **Navegação Moderna**: Transição fluída entre ecrãs com Jetpack Navigation Compose (`2.10.2`) e `hilt-navigation-compose`.
- **Interface Material 3**: Design moderno e adaptativo com componentes Jetpack Compose e inputs otimizados (`OutlinedTextField`, botões e gestão de teclado).

### 🛠️ Tecnologias e Bibliotecas Utilizadas
- **Linguagem**: Kotlin
- **UI Toolkit**: Jetpack Compose & Material 3
- **Injeção de Dependências**: Dagger Hilt (`2.60.1`) + KSP (`2.3.14`)
- **Backend & BaaS**: Firebase BoM (`35.1.0`), Firebase Auth & Cloud Firestore
- **Assincronicidade**: Kotlin Coroutines & `kotlinx-coroutines-play-services` (`.await()`)
- **Navegação**: Jetpack Navigation Compose (`2.10.2`)

---

## ⚙️ Como Executar os Projetos

1. Certifique-se de que tem o **Android Studio** instalado.
2. Clone o repositório para a sua máquina:
   ```bash
   git clone https://github.com/ZeenPVZ/Trabalho-Aulas-PDM.git
   ```
3. Abra a pasta do projeto pretendido (`PrimeiraApp - Gestão de Hábitos`, `SegundaApp - RadarTech` ou `TerceiraApp - Lista de Compras`) no **Android Studio**.
4. Aguarde a sincronização do Gradle (`Sync Project with Gradle Files`).
5. Execute a aplicação num Emulador Android ou Dispositivo Físico.
