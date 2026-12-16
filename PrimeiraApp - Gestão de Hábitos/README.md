# PrimeiraApp — Gestão de Hábitos

Aplicação Android simples para acompanhar hábitos diários. Foi desenvolvida em Kotlin e Jetpack Compose para praticar interfaces declarativas, estado e funções com dados imutáveis.

## Funcionalidades

- Apresenta uma lista inicial de hábitos, como ler, limpar a casa e beber água.
- Permite marcar e desmarcar cada hábito como concluído.
- Atualiza a interface quando o estado da lista muda.

## Organização e conceitos

- `MainActivity` aplica o tema e inicia `HabitView`.
- `HabitView` mantém a lista de hábitos em estado Compose com `remember` e `mutableStateOf`.
- `HabitRow` apresenta um hábito e comunica a ação do botão através de um callback.
- `toggleHabit` é uma função pura: recebe uma lista e um índice, e devolve uma nova lista com o hábito correspondente atualizado.

## Benefícios desta organização

- A função pura `toggleHabit` pode ser entendida e testada sem iniciar a interface Android.
- O componente `HabitRow` separa a apresentação de cada linha da lógica do ecrã.
- A cópia imutável da lista ajuda o Compose a observar as alterações e recompor a interface.

## Limitações atuais

Os hábitos são guardados apenas no estado em memória. Não há persistência local, ViewModel nem acesso a uma fonte de dados; ao reiniciar a aplicação, a lista volta aos valores iniciais.

## Executar

Abre esta pasta no Android Studio, sincroniza o Gradle e executa a configuração `app` num emulador ou dispositivo Android.
