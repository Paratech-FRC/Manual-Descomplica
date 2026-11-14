# 🤖 Template WPILib Explicada

Guia em português para quem está começando com o **template Command-Based da WPILib** (Java).
Aqui você entende o que cada arquivo faz e como todos se conectam.

---

## 📑 Sumário

- [A ideia geral](#-a-ideia-geral)
- [Estrutura de pastas](#-estrutura-de-pastas)
- [Main.java](#mainjava)
- [Robot.java](#robotjava)
- [RobotContainer.java](#robotcontainerjava)
- [Constants.java](#constantsjava)
- [ExampleSubsystem.java](#examplesubsystemjava)
- [ExampleCommand.java](#examplecommandjava)
- [Autos.java](#autosjava)
- [Como tudo se conecta](#-como-tudo-se-conecta)
- [Dicas para começar](#-dicas-para-começar)

---

## 💡 A ideia geral

O código do robô é dividido em peças, cada uma com uma função:

| Peça | O que é |
|------|---------|
| **Subsistema** | Representa um mecanismo do robô (base, intake, shooter...). Guarda os motores e sensores. |
| **Comando** | Uma ação (andar, girar, atirar...). Usa os subsistemas. |
| **RobotContainer** | Liga tudo: cria os subsistemas, conecta botões a comandos e escolhe o autônomo. |
| **Robot** | Controla os modos do robô (desligado, autônomo, teleoperado...). |
| **Constants** | Guarda os valores fixos (portas, velocidades, medidas...). |
| **Main** | Liga o programa. Não se mexe nele. |

> **Analogia:** o subsistema é o corpo (braço, pernas), o comando é a ordem
> ("levanta o braço") e o RobotContainer é o cérebro que decide quem recebe qual ordem.

---

## 📁 Estrutura de pastas

```text
src/main/java/frc/robot/
├── Main.java
├── Robot.java
├── RobotContainer.java
├── Constants.java
├── commands/
│   ├── Autos.java
│   └── ExampleCommand.java
└── subsystems/
    └── ExampleSubsystem.java
```

Outras coisas que aparecem no projeto:

| Item | Para que serve |
|------|----------------|
| `build.gradle` | Configurações do projeto (versões, número da equipe, etc.). |
| `vendordeps/` | Bibliotecas externas, como a das controladoras de motor. |
| `src/main/deploy/` | Arquivos que vão junto para o robô (trajetórias, etc.). |

---

## Main.java

É a **porta de entrada**. Quando o robô liga, o programa começa aqui.

Ele só chama `RobotBase.startRobot(Robot::new)`, que cria o `Robot` e inicia o loop principal.

> ✅ Não precisa mexer, a não ser que você renomeie a classe `Robot`.

---

## Robot.java

Controla o que o robô faz em cada **modo**. O robô sempre está em um destes:

| Modo | Descrição |
|------|-----------|
| **Disabled** | Desligado, sem se mover. |
| **Autonomous** | Roda sozinho, sem piloto (começo da partida). |
| **Teleoperated** | Pilotado pelo controle. |
| **Test** | Modo de testes. |

### Métodos importantes

| Método | Quando roda | O que faz |
|--------|-------------|-----------|
| `Robot()` | Uma vez, ao ligar | Cria o `RobotContainer`. |
| `robotPeriodic()` | A cada 20 ms, em qualquer modo | Roda o `CommandScheduler`, que faz os comandos funcionarem. |
| `autonomousInit()` | Uma vez, quando o autônomo começa | Pega o comando de autônomo e agenda ele. |
| `teleopInit()` | Uma vez, quando o teleoperado começa | Cancela o autônomo para ele não continuar no controle manual. |
| `...Periodic()` | A cada 20 ms no modo ativo | No estilo Command-Based quase não se usa. |

> ⚠️ Sem a linha `CommandScheduler.getInstance().run()` no `robotPeriodic()`,
> **nenhum comando roda**.

---

## RobotContainer.java

É o **centro de ligação** do código.

- Cria os subsistemas (ex: `new ExampleSubsystem()`).
- Cria o controle (ex: `CommandXboxController`), usando a porta definida no `Constants`.
- **`configureBindings()`**: liga botões a comandos. Exemplo: "quando apertar o botão A, rodar tal comando". Usa *Triggers*, que são condições que disparam comandos.
- **`getAutonomousCommand()`**: devolve o comando que roda no autônomo, normalmente vindo da classe `Autos`.

---

## Constants.java

Guarda todos os valores que **não mudam** durante a partida: IDs CAN, portas USB, velocidades, dimensões do robô e configurações dos mecanismos.

**Vantagem:** se um número muda, você troca em um único lugar, em vez de procurar pelo código inteiro.

Costuma ser dividido em classes menores por assunto:

```java
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }
}
```

---

## ExampleSubsystem.java

Representa um **mecanismo do robô**. É onde ficam os motores, sensores e os métodos que dizem o que o mecanismo sabe fazer.

| Parte | Função |
|-------|--------|
| Construtor | Configura motores e sensores. |
| Métodos de ação | Ex: ligar o motor, parar, ler um sensor. |
| `periodic()` | Roda a cada 20 ms, mesmo sem comando ativo. Bom para atualizar o Shuffleboard ou ler sensores. |
| `simulationPeriodic()` | Igual, mas só no simulador. |

> 📌 Só **um comando por vez** pode usar um subsistema. Por isso o comando
> precisa declará-lo com `addRequirements()`.

---

## ExampleCommand.java

Uma **ação do robô**. Todo comando tem 4 partes principais:

| Método | Quando roda |
|--------|-------------|
| `initialize()` | Uma vez, quando o comando começa. |
| `execute()` | Sem parar (a cada 20 ms) enquanto o comando estiver ativo. |
| `end(interrupted)` | Uma vez, quando o comando termina ou é interrompido. Bom para parar motores. |
| `isFinished()` | Devolve `true` quando o comando deve acabar. Se devolver sempre `false`, só termina se for cancelado. |

---

## Autos.java

Organiza os **autônomos**. Cada autônomo é um método que devolve um `Command`, geralmente juntando vários comandos menores:

| Função | O que faz |
|--------|-----------|
| `Commands.sequence(...)` | Roda os comandos **um de cada vez**, na ordem. |
| `Commands.parallel(...)` | Roda os comandos **ao mesmo tempo**. |

```java
public static Command exampleAuto(ExampleSubsystem subsystem) {
  return Commands.sequence(subsystem.exampleMethodCommand(), new ExampleCommand(subsystem));
}
```

---

## 🔗 Como tudo se conecta

```mermaid
flowchart TD
    A[Main] --> B[Robot]
    B --> C[RobotContainer]
    C --> D[Subsistemas]
    C --> E[Botões do controle]
    C --> F[Autos]
    E -->|aciona| G[Comandos]
    F -->|monta| G
    G -->|usam| D
    B -->|robotPeriodic roda o CommandScheduler| G
```

Passo a passo:

1. O robô liga e o `Main` chama o `Robot`.
2. O `Robot` cria o `RobotContainer`.
3. O `RobotContainer` cria os subsistemas e liga os botões aos comandos.
4. No **autônomo**, o `Robot` pede ao `RobotContainer` o comando de autônomo (que vem do `Autos`) e agenda ele.
5. No **teleoperado**, quando o piloto aperta um botão, o comando ligado a ele é agendado.
6. A cada 20 ms o `CommandScheduler` (chamado no `robotPeriodic`) roda os comandos ativos, que mexem nos subsistemas.

---

## 🚀 Dicas para começar

- **Novo mecanismo:** copie o `ExampleSubsystem`, renomeie e coloque os motores dele.
- **Nova ação:** copie o `ExampleCommand`, renomeie e preencha `initialize`, `execute`, `end` e `isFinished`.
- **Ligar botão a ação:** use o `configureBindings()` no `RobotContainer`.
- **Novo autônomo:** adicione um método novo no `Autos`.
- **Número solto no código?** Considere movê-lo para o `Constants`.

---

## 📚 Referências

- [Documentação oficial da WPILib](https://docs.wpilib.org)

> Este guia explica o template oficial da WPILib, que é distribuído sob a licença BSD.
