# Automacao residencial com Command

Simulacao de automacao residencial com o padrao Command. O historico de acoes e
salvo em disco e pode ser reaplicado para recuperar o estado dos dispositivos
depois de uma pane.

## Contexto do problema

O controle da residencia opera luz, TV, som, ventilador de teto, portao da
garagem, banheira de hidromassagem e controle de seguranca. Ao iniciar uma
recuperacao, o programa le os comandos registrados e os executa na ordem
original, reconstruindo o estado configurado.

## Modelo de prompt para exercicios semelhantes

Use este roteiro para pedir orientacao sem solicitar que a IA entregue a
solucao pronta:

> Estou estudando [padrao ou conceito] e preciso resolver [resumo do problema].
> O contexto envolve [sistema, atores ou dispositivos] e preciso atender a
> [requisitos principais]. Explique como decompor o problema em etapas, quais
> responsabilidades cada componente deve ter e como posso verificar o
> resultado. Nao escreva a implementacao completa; destaque as decisoes que
> devo tomar e os casos que preciso testar.

Adapte apenas os trechos entre colchetes. Mantenha o pedido focado em
explicacao, responsabilidades e verificacao, sem incluir uma resposta pronta.

## Etapas da solucao

1. Modelar os dispositivos e as operacoes que alteram seus estados.
2. Encapsular cada operacao em um comando executavel.
3. Registrar os comandos em um arquivo e carrega-los na ordem gravada.
4. Simular uma pane criando uma residencia nova e reaplicando o historico.

Cada etapa sera registrada em commits curtos em portugues para que o historico
explique a evolucao da solucao.

## Execucao

Requer Java 17 ou superior. No PowerShell, na raiz do projeto:

```powershell
javac -d out (Get-ChildItem src\main\java -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out br.com.automacao.Main
```

O programa registra cada acao em `data/residencia.commands`, imprime o estado
configurado e cria uma nova residencia para simular a pane. O historico e
reaplicado e os estados antes e depois sao comparados. Para usar outro arquivo,
informe seu caminho como argumento ao executar `Main`.
