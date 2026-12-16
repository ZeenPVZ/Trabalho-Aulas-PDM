# Trabalho de PDM

Aplicações Android desenvolvidas em **Kotlin** no âmbito da unidade curricular de **Programação de Dispositivos Móveis (PDM)**. Cada aplicação é um projeto Gradle independente e explora conceitos diferentes de Android, Jetpack Compose e arquitetura.

---

## 📂 Estrutura do repositório

- **[PrimeiraApp — Gestão de Hábitos](<PrimeiraApp - Gestão de Hábitos/README.md>)** — estado e funções em Jetpack Compose.
- **[SegundaApp — RadarTech](<SegundaApp - RadarTech/README.md>)** — notícias da API Hacker News, navegação e ViewModel.
- **[TerceiraApp — Lista de Compras](<TerceiraApp - Lista de Compras/README.md>)** — autenticação, carrinhos e produtos com Firebase.
- **[QuartaApp — Clean Architecture](<QuartaApp - Clean Architecture/README.md>)** — camadas Presentation, Domain e Data com Hilt.

---

## 🏃‍♂️ Primeira App: Gestão de Hábitos

Aplicação simples para marcar hábitos diários como concluídos.

### 🚀 Funcionalidades e conceitos

- Lista inicial de hábitos e botões para os concluir ou reabrir.
- Estado guardado com `remember` e `mutableStateOf`.
- Função pura `toggleHabit`, que devolve uma nova lista ao alterar um hábito.
- Componentes Compose como `Scaffold`, `Column`, `Row`, `Text` e `Button`.

**Tecnologias:** Kotlin, Jetpack Compose e Material 3. Os dados permanecem em memória durante a execução.

[Consultar o README da PrimeiraApp](<PrimeiraApp - Gestão de Hábitos/README.md>).

---

## 📱 Segunda App: RadarTech

Leitor de notícias de tecnologia que obtém artigos da API Algolia do Hacker News.

### 🚀 Funcionalidades e conceitos

- Separadores para Destaques, Tecnologia e Ciências.
- Lista e ecrã de detalhe dos artigos.
- Partilha de artigos e favoritos mantidos durante a sessão.
- ViewModel com `StateFlow` e apresentação de carregamento, erro, lista vazia e resultados.
- Navegação Compose com `Scaffold`, barra superior e barra inferior.

**Tecnologias:** Kotlin, Jetpack Compose, Material 3, Navigation Compose, ViewModel, StateFlow e OkHttp. A documentação individual descreve a separação atual entre UI, ViewModel e repositório.

[Consultar o README da SegundaApp](<SegundaApp - RadarTech/README.md>).

---

## 🛒 Terceira App: Lista de Compras

Aplicação para criar carrinhos de compras e gerir os produtos de cada carrinho.

### 🚀 Funcionalidades e conceitos

- Registo e início de sessão com Firebase Authentication.
- Carrinhos associados ao utilizador e produtos com quantidade.
- Marcação de produtos como concluídos.
- Dados sincronizados com Cloud Firestore.
- ViewModels, repositórios, flows e estados `Loading`, `Success` e `Error`.
- Injeção de dependências com Dagger Hilt.

**Tecnologias:** Kotlin, Jetpack Compose, Firebase Authentication, Cloud Firestore, Coroutines, Navigation Compose e Hilt.

> Para executar esta app, é necessária uma configuração Firebase válida. Consulta o README da TerceiraApp.

[Consultar o README da TerceiraApp](<TerceiraApp - Lista de Compras/README.md>).

---

## 🧱 Quarta App: Clean Architecture

Leitor de artigos baseado na API Algolia do Hacker News, organizado para praticar arquitetura em camadas.

### 🚀 Funcionalidades e conceitos

- Listagem de artigos por categoria, ecrã de detalhe, partilha e favoritos durante a sessão.
- Camada **Presentation** com ecrãs Compose, navegação e ViewModel.
- Camada **Domain** com o modelo `Article` e o contrato do repositório.
- Camada **Data** com a implementação do repositório e `ArticleRemoteDataSource` para OkHttp e JSON.
- Estados tipados de carregamento, sucesso e erro.
- Injeção de dependências com Hilt.

**Tecnologias:** Kotlin, Jetpack Compose, Material 3, Navigation Compose, StateFlow, OkHttp, Hilt e KSP.

[Consultar o README da QuartaApp](<QuartaApp - Clean Architecture/README.md>).

---

## ⚙️ Como executar os projetos

1. Instala e abre o **Android Studio**.
2. Clona o repositório:

   ```bash
   git clone https://github.com/ZeenPVZ/Trabalho-Aulas-PDM.git
   ```

3. Abre no Android Studio a pasta da aplicação que queres executar. Cada app tem a sua própria configuração Gradle.
4. Aguarda a sincronização do Gradle e executa a configuração `app` num emulador ou dispositivo Android.

A SegundaApp e a QuartaApp precisam de acesso à Internet para carregar artigos. A TerceiraApp requer também a configuração Firebase indicada no seu README.
