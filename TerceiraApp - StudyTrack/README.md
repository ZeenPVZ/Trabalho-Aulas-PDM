# 📚 TerceiraApp — StudyTrack

Aplicação Android para organizar disciplinas, registar sessões de estudo e acompanhar objetivos semanais, com autenticação de utilizadores e persistência na cloud via Firebase.

## 🛠️ Tecnologias

- **Kotlin**
- **Jetpack Compose** & **Material 3**
- **Navigation Compose**
- **Firebase Authentication** (email e palavra-passe)
- **Firebase Firestore** (regras de segurança em `firestore.rules`)
- **Firebase Analytics**
- **Dagger Hilt** & **KSP**
- **Kotlin Coroutines** & **StateFlow**

## 📱 Funcionalidades

- **Autenticação:** criar conta, iniciar sessão e terminar sessão com Firebase Authentication.
- **Ecrã inicial:** cabeçalho com o título `StudyTrack` e o botão `Terminar sessão`, além do acesso às disciplinas.
- **Disciplinas:** criar e consultar as disciplinas do utilizador autenticado.
- **Sessões de estudo:** registar sessões (disciplina, duração e descrição) e consultar o histórico.
- **Objetivos semanais:** definir metas semanais por disciplina e calcular o progresso semanal.

## 🏗️ Arquitetura

A aplicação segue uma organização em camadas inspirada em **Clean Architecture** e **MVVM**:

- **Presentation (`presentations/`, `navigation/`, `viewmodel/`):** ecrãs Compose (`AccountEntryScreen`, `AccountFormScreen`, `HomeScreen`, `SubjectsScreen`, `StudySessionsScreen`, `StudySessionHistory`, `StudyGoalScreen`, `StudyProgressCard`), navegação (`StudyTrackNavigation`) e ViewModels (`AuthViewModel`, `SubjectsViewModel`, `StudySessionsViewModel`, `StudyGoalsViewModel`).
- **Domain (`domain/`):** regras de negócio e utilitários (`StudyProgress.kt`, `StudyValidation.kt`, `WeekUtils.kt`).
- **Model (`model/`):** entidades `Subject`, `StudySession` e `StudyGoal`.
- **Data (`data/`):** dividida em `repository/` e `datasource/`. Os repositórios validam os dados e os Data Sources remotos comunicam com o Firestore.
- **DI (`di/`):** módulos Hilt (`FirebaseModule`, `SubjectDataSourceModule`, `StudySessionsDataSourceModule`, `StudyGoalDataSourceModule`) que fornecem Firebase e ligam interfaces aos Data Sources remotos via `@Binds`.

## 🔄 Fluxo de dados

`UI → ViewModel → Repository → Data Source → Firebase (Auth / Firestore)`

Os resultados regressam à interface através de `StateFlow`, representados pelo `ResultWrapper`:

- `Loading` — operação em curso.
- `Success` — operação concluída.
- `Error` — falha na operação com mensagem associada.

## 🔐 Segurança (Firestore)

As regras em `firestore.rules` (configuradas em `firebase.json`) garantem que cada utilizador autenticado apenas acede e altera os documentos sob `users/{uid}/`:

- `users/{uid}/subjects/{subjectId}`
- `users/{uid}/sessions/{sessionId}`
- `users/{uid}/goals/{goalId}`

## 🧪 Testes

A lógica de estudo pode ser verificada com testes unitários. As interfaces dos Data Sources permitem usar implementações falsas nos testes dos Repositories.

## ✅ Benefícios da arquitetura

- **Testabilidade:** permite testar componentes isoladamente.
- **Substituição de fontes:** facilita trocar a implementação do acesso aos dados.
- **Single Responsibility:** cada classe tem uma responsabilidade clara.
- **Manutenção:** facilita localizar e evoluir funcionalidades.

## ⚙️ Configuração do Firebase

Por razões de segurança, o ficheiro `app/google-services.json` **não está incluído** neste repositório. Para compilar e executar a aplicação:

1. Cria ou seleciona um projeto na [Firebase Console](https://console.firebase.google.com/).
2. Ativa **Authentication** (método Email/Password) e **Cloud Firestore**.
3. Regista uma app Android com o package name `com.example.studytrack`.
4. Transfere o ficheiro `google-services.json` e coloca-o em `TerceiraApp - StudyTrack/app/google-services.json`.
5. (Opcional) Publica as regras de `firestore.rules` no projeto Firebase.

## ▶️ Executar

1. Abre a pasta `TerceiraApp - StudyTrack` no Android Studio.
2. Garante que `app/google-services.json` está presente.
3. Aguarda a sincronização do Gradle.
4. Executa a configuração `app` num emulador ou dispositivo Android.
