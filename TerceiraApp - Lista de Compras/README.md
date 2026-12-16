# TerceiraApp — Lista de Compras

Aplicação Android para gerir carrinhos de compras e os respetivos produtos. Usa Firebase Authentication para contas de utilizador e Cloud Firestore para guardar e sincronizar os dados.

## Funcionalidades

- Registo e início de sessão com email e palavra-passe.
- Criação e listagem de carrinhos associados ao utilizador autenticado.
- Adição de produtos com quantidade a um carrinho.
- Marcação de produtos como concluídos.
- Observação das alterações do Firestore através de flows.

## Organização e conceitos

- Os ecrãs Compose ficam organizados por áreas, como login, carrinhos e detalhes.
- ViewModels como `KartViewModel` coordenam as ações e publicam o estado observado pela interface.
- Repositórios como `KartRepository`, `ProductRepository` e `LoginRepository` concentram operações sobre Firebase.
- `AppModule` fornece instâncias de `FirebaseAuth` e `FirebaseFirestore` ao Hilt.
- `ResultWrapper` representa estados de carregamento, sucesso e erro.

## Benefícios da arquitetura

- Os ecrãs não precisam de construir diretamente as dependências do Firebase para os fluxos geridos pelos ViewModels.
- A injeção Hilt torna explícitas as dependências dos ViewModels e repositórios.
- Os repositórios concentram operações de autenticação e persistência, e o `ResultWrapper` dá uma forma comum de representar resultados assíncronos.

## Configuração do Firebase

Para executar a aplicação, configura um projeto Firebase com Authentication por email/palavra-passe e Cloud Firestore. O ficheiro `google-services.json` deve estar no local esperado pelo plugin Google Services dentro do projeto.

## Executar

Abre esta pasta no Android Studio, sincroniza o Gradle e executa a configuração `app` num emulador ou dispositivo Android. A sincronização e o arranque dependem da configuração Firebase descrita acima.
