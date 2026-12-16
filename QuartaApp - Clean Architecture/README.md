# QuartaApp — Clean Architecture

Aplicação Android de artigos de tecnologia, construída para praticar separação de camadas e injeção de dependências. Consome a API Algolia do Hacker News e apresenta listas e detalhes em Jetpack Compose.

## Funcionalidades

- Carrega artigos da API e filtra os resultados pelas abas Destaques, Tecnologia e Ciências.
- Apresenta estados de carregamento, sucesso e erro, incluindo repetição do pedido.
- Abre detalhes, partilha um artigo e permite marcá-lo como favorito durante a sessão.

## Camadas

- **Presentation:** ecrãs Compose, navegação e `ArticlesViewModel`.
- **Domain:** modelo `Article` e contrato `ArticleRepository`.
- **Data:** implementação do repositório e `ArticleRemoteDataSource`, que faz o pedido OkHttp e interpreta o JSON.
- **DI:** Hilt liga o contrato do repositório à implementação; o ViewModel recebe o contrato por injeção.

## Benefícios

- **Testabilidade:** o ViewModel depende de um contrato, permitindo fornecer uma implementação falsa em testes.
- **Troca da fonte de dados:** pode ser criada outra implementação do contrato sem alterar os ecrãs nem a navegação.
- **Responsabilidade única:** Compose apresenta os dados, o ViewModel coordena estado e ações, o repositório coordena acesso aos dados e o Data Source trata da API.
- **Injeção de dependências:** Hilt constrói e liga os objetos, em vez de o ViewModel instanciar diretamente a implementação do repositório.

## Executar

Abre esta pasta no Android Studio, sincroniza o Gradle e executa a configuração `app` num emulador ou dispositivo Android. A aplicação precisa de acesso à Internet para carregar artigos.
