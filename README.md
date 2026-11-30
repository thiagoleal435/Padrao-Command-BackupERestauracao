# Padrao-Command-BackupERestauracao

Exemplo em Java do padrão Command para automatizar dispositivos de uma
residência e recuperar suas configurações reaplicando, em ordem, o histórico de
comandos salvo em disco.

## Estrutura

- `Command`: contrato para executar e serializar um comando.
- `SmartHomeCommand`: representa as ações dos dispositivos e reconstrói comandos
  a partir dos registros salvos.
- `SmartHome`: reúne os dispositivos automatizados da residência.
- `Sound`, `Television`, `CeilingFan`, `GarageDoor`, `HotTub`, `Light` e
  `SecurityControl`: modelos dos dispositivos e seus estados.
- `CommandHistory`: executa comandos, grava o histórico e o carrega para
  reaplicar as ações na ordem original.
- `Main`: demonstra a configuração dos dispositivos, simula uma pane com uma
  nova instância da residência e confirma que a recuperação restaurou os
  estados.

## Como executar

Requer Java 17 ou superior, com `javac` e `java` disponíveis no `PATH`.
Execute na raiz do repositório, usando PowerShell:

```powershell
javac -d out (Get-ChildItem src\main\java -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out br.com.automacao.Main
```

O histórico é salvo em `data/residencia.commands`. Para usar outro arquivo,
informe seu caminho como argumento:

```powershell
java -cp out br.com.automacao.Main caminho\para\historico.commands
```

O programa imprime os estados antes e depois da pane. A recuperação reaplica
28 comandos e verifica que os estados resultantes correspondem aos originais.

## Roteiro reutilizável para exercícios semelhantes

Ao documentar outra solução baseada em um padrão de projeto, adapte este
roteiro:

- **Problema e objetivo:** explique o que se repete ou precisa ser centralizado
  e qual comportamento o enunciado exige.
- **Padrão escolhido:** justifique por que o padrão resolve o problema sem
  adicionar complexidade desnecessária.
- **Responsabilidades:** descreva cada classe, o ciclo de vida dos dados e como
  os clientes acessam o resultado.
- **Execução e resultado:** informe dependências, comandos de execução e o que
  deve ser observado.
- **Avaliação da resposta inicial:** indique de forma específica o que ficou
  incompleto, excessivo ou diferente do enunciado.
- **Melhoria aplicada:** relacione cada ajuste ao requisito atendido, destacando
  simplicidade e possibilidade de acesso ou extensão.

### Modelo curto de reflexão

**O que a IA fez e por que não serviu totalmente:** [limitação, excesso,
omissão ou ajuste necessário em relação ao enunciado].

**Por que meu ajuste melhorou:** [como a alteração atende melhor ao padrão
pedido, aos requisitos e à simplicidade].

## Prompts para pedir orientação sem receber a solução

Se o objetivo é aprender e desenvolver a resposta por conta própria, formule o
pedido como uma solicitação de orientação. Diga explicitamente para a IA não
escrever o programa, não entregar a resposta final e não alterar os arquivos.

### Prompt inicial

> Quero resolver este exercício por conta própria. Não escreva código, não
> forneça a solução pronta e não altere meus arquivos. Ajude-me a entender o
> enunciado: quais são os requisitos, quais conceitos devo estudar e que
> decisões preciso tomar? Faça perguntas orientadoras e dê apenas uma próxima
> pista por vez. Espere minha tentativa antes de avançar.

### Prompt para avançar uma etapa

> Considerando o que já tentei e o requisito [descreva o requisito], indique
> somente o próximo passo que devo investigar. Não implemente nem escreva a
> resposta por mim. Explique como posso verificar se minha própria tentativa
> está correta e espere meu retorno.

### Prompt para revisar uma tentativa

> Compare minha tentativa com os requisitos do enunciado. Não reescreva o código
> nem apresente uma solução completa. Aponte primeiro o requisito que ainda não
> atendi, explique o problema com uma pista e sugira um teste ou pergunta que me
> ajude a corrigi-lo.

Remova ou adapte esses limites somente se quiser que a IA passe de tutora a
implementadora.

## Histórico de commits como documentação

O histórico do repositório deve contar, em ordem, como a solução evoluiu.
Antes de finalizar, pergunte: “Quem lê o histórico de commits consegue entender
as etapas e as decisões da solução?” Se não, esclareça as mensagens.

- Faça um commit em português para cada etapa de implementação sugerida e
  realizada; não registre etapas ainda não implementadas.
- Mantenha cada commit curto e agrupe apenas ajustes correlatos da mesma etapa.
- Escreva uma mensagem que resuma o conjunto de alterações e revele a progressão
  da solução, sem tentar colocar todo o detalhamento no título.
- Use comentários de linha no GitHub para explicar decisões pontuais e
  comentários no código apenas quando ajudarem a entender uma escolha não
  óbvia.
- Revise a sequência completa de mensagens como uma narrativa: cada passo deve
  fazer sentido em relação ao anterior e ao problema.

Exemplo de sequência para este exercício:

1. Registra o problema e o modelo de prompt
2. Modela os dispositivos da residência
3. Encapsula ações em comandos
4. Persiste e recupera o histórico de comandos
5. Demonstra a recuperação após pane
