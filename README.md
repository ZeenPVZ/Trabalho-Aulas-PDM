# Trabalho de PDM (Programação para Dispositivos Móveis)

Repositório de trabalhos práticos desenvolvidos no âmbito da unidade curricular de **Programação para Dispositivos Móveis (PDM)**. O repositório encontra-se organizado em pastas separadas para cada aplicação desenvolvida.

---

## 📂 Estrutura do Repositório

- **`PrimeiraApp/`**: Primeira aplicação Android desenvolvida (Gestão de Hábitos / Tarefas com Jetpack Compose).
- **`SegundaApp/`**: Segunda aplicação Android desenvolvida (**Radar Tech** - Leitor de Notícias e Artigos de Tecnologia integrado com a API pública do Hacker News).

---

## 📱 Segunda App: Radar Tech (SegundaApp)

Aplicação desenvolvida em **Kotlin** e **Jetpack Compose** que consome notícias de tecnologia em tempo real.

### 🚀 Funcionalidades Principais
- **Listagem de Artigos em Tempo Real**: Consumo da API pública da Algolia (Hacker News) através de `OkHttp`.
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

### 🛠️ Tecnologias e Bibliotecas Utilizadas
- **Linguagem**: Kotlin
- **UI Toolkit**: Jetpack Compose & Material 3
- **Arquitetura**: MVVM (Model-View-ViewModel) com Coroutines e `StateFlow`
- **Navegação**: Jetpack Navigation Compose (`2.10.2`)
- **Networking**: OkHttp (`5.5.1`) para pedidos HTTP em background

---

## ⚙️ Como Executar o Projeto

1. Certifique-se de que tem o **Android Studio** instalado (versão mais recente recomendada).
2. Clone o repositório para a sua máquina:
   ```bash
   git clone https://github.com/ZeenPVZ/Trabalho-Aulas-PDM.git
   ```
3. Abra a pasta correspondente (`PrimeiraApp` ou `SegundaApp`) no **Android Studio**.
4. Aguarde a sincronização do Gradle (`Sync Project with Gradle Files`).
5. Execute a aplicação num Emulador Android ou Dispositivo Físico (com permissão de Internet ativa).
