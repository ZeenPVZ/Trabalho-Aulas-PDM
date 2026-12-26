# Trabalho de PDM

Aplicações Android desenvolvidas em **Kotlin** no âmbito da unidade curricular de **Programação de Dispositivos Móveis (PDM)**. Cada aplicação é um projeto Gradle independente e explora conceitos diferentes de Android, Jetpack Compose e arquitetura.

---

## 📂 Estrutura do repositório

- **[PrimeiraApp — Gestão de Hábitos](<PrimeiraApp - Gestão de Hábitos/README.md>)** — estado e funções em Jetpack Compose.
- **[SegundaApp — RadarTech](<SegundaApp - RadarTech/README.md>)** — notícias da API Hacker News, navegação e ViewModel.
- **[TerceiraApp — StudyTrack](<TerceiraApp - StudyTrack/README.md>)** — disciplinas, sessões de estudo, objetivos semanais e autenticação Firebase.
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

## 📖 Terceira App: StudyTrack

Aplicação Android para organizar disciplinas, registar sessões de estudo e acompanhar objetivos semanais, com autenticação e persistência na cloud.

### 🚀 Funcionalidades e conceitos

- Autenticação de utilizadores (criar conta, iniciar sessão e terminar sessão) com Firebase Authentication.
- Criação e consulta de disciplinas, registo e histórico de sessões de estudo e definição de objetivos semanais com cálculo de progresso.
- Arquitetura em camadas (**Presentation**, **Domain**, **Data** e **DI**) com Hilt, `StateFlow` e `ResultWrapper` (`Loading`, `Success`, `Error`).
- Regras de segurança no Firestore (`firestore.rules`) que restringem o acesso aos dados de cada utilizador.
- Interface declarativa em Jetpack Compose, Material 3 e Navigation Compose.

**Tecnologias:** Kotlin, Jetpack Compose, Material 3, Navigation Compose, Firebase Auth, Firebase Firestore, Firebase Analytics, Hilt, KSP, Coroutines e StateFlow.

[Consultar o README da TerceiraApp](<TerceiraApp - StudyTrack/README.md>).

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

A SegundaApp e a QuartaApp precisam de acesso à Internet para carregar artigos. A TerceiraApp requer acesso à Internet e o ficheiro `app/google-services.json` do teu projeto Firebase (não incluído no repositório).
