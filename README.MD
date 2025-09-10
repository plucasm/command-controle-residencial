## 🎮 Sistema de Controle de Automação Residencial

Um sistema de controle remoto implementado em Java utilizando o padrão de projeto Command para controlar dispositivos domésticos inteligentes.

***

## 📋 Sobre o Projeto

Este projeto implementa um controle remoto universal que permite gerenciar diversos dispositivos de automação residencial através do padrão Command, proporcionando desacoplamento entre o invoker (controle) e os receivers (dispositivos).

***

## 🏗️ Estrutura do Projeto

![Estrutura de pastas](controledeautomacao/img/estruturaCommand.png)

***

## 🎯 Funcionalidades

### __Dispositivos Suportados__

* 💡 Luzes: Ligar/Desligar
* 📺 Televisão: Ligar/Desligar e controlar volume
* 🚪 Portão: Abrir/Fechar
* ❄️ Ar Condicionado: Ligar/Desligar e controlar temperatura

### __Comandos Especiais__

* Macro Command: Executa múltiplos comandos simultaneamente
* Slot System: 7 slots configuráveis para diferentes comandos
* Undo: Suporte a operações de desfazer

***

## 🛠️ Tecnologias Utilizadas

* Java 17
* Maven
* Padrão Command
* Programação Orientada a Objetos

***

## 🚀 Como Executar

1. Clone o repositório: <br>
`git clone https://github.com/plucasm/command-controle-residencial` <br>
`cd command-controle-residencial` <br>
`cd controledeautomacao` 
<br><br>
2. Compile o projeto: <br>
`mvn compile` <br>
<br>
3. Execute a aplicação: <br>
`mvn exec:java -Dexec.mainClass="apresentacao.Main"`

***

## 📖 Exemplo de Uso

![Exemplo de uso](controledeautomacao/img/exemploUsoCommand.png)

***

## 🎨 Padrão Command Implementado

O projeto segue rigorosamente o padrão Command:

* `Command`: Interface com métodos `execute()` e `undo()`

* `Concrete Commands`: Implementações específicas para cada dispositivo

* `Invoker`: `ControleRemoto` que invoca os comandos

* `Receiver`: Dispositivos que executam as ações reais

* `Client`: Classe `Main` que configura e utiliza o sistema

***

## 🔧 Personalização

### __Adicionar Novo Dispositivo__

1. Crie um novo receptor em `receptores/`
2. Implemente os comandos correspondentes em `comandos/`
3. Configure no controle remoto:

![Exemplo: Adicionar ventilador](controledeautomacao/img/exemploVentilador.png)

***

# ⭐ Se este projeto foi útil, deixe uma estrela no repositório!

