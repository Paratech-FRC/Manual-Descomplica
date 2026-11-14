# Componentes do Robô FRC Explicados

Guia em português para quem está começando em robótica FRC.
Aqui você entende o que cada componente eletrônico do robô faz, como eles se conectam e como aparecem no código.

---

## Sumário

- [A ideia geral](#a-ideia-geral)
- [Caminho da energia](#caminho-da-energia)
- [Bateria](#bateria)
- [Disjuntor principal](#disjuntor-principal)
- [Distribuidor de energia (PDH ou PDP)](#distribuidor-de-energia-pdh-ou-pdp)
- [roboRIO](#roborio)
- [Rádio](#rádio)
- [Motores](#motores)
- [Controladoras de motor](#controladoras-de-motor)
- [Barramento CAN](#barramento-can)
- [Sensores](#sensores)
- [Pneumática](#pneumática)
- [Luz de sinalização do robô (RSL)](#luz-de-sinalização-do-robô-rsl)
- [Como tudo se conecta](#como-tudo-se-conecta)
- [Como os componentes aparecem no código](#como-os-componentes-aparecem-no-código)
- [Dicas para começar](#dicas-para-começar)

---

## A ideia geral

O robô pode ser dividido em quatro grupos, cada um com um papel:

| Grupo | Componentes | Função |
|-------|-------------|--------|
| **Energia** | Bateria, disjuntor principal, distribuidor | Fornecer e distribuir eletricidade para tudo. |
| **Controle** | roboRIO, rádio | Rodar o código e se comunicar com o controle do piloto. |
| **Atuadores** | Motores, controladoras, pneumática | Transformar energia em movimento. |
| **Sensores** | Encoders, giroscópio, câmeras, limit switches | Dizer ao código o que está acontecendo no robô. |

> **Analogia:** a bateria é o alimento, o roboRIO é o cérebro, os sensores são os sentidos,
> os motores são os músculos e os fios são o sistema nervoso e os vasos sanguíneos.

---

## Caminho da energia

Toda a eletricidade do robô segue este caminho:

1. A **bateria** fornece 12 V.
2. O **disjuntor principal** liga e desliga o robô inteiro.
3. O **distribuidor de energia** reparte a corrente em vários canais, cada um com sua proteção.
4. Cada canal alimenta um componente: roboRIO, rádio, controladoras de motor, etc.

Fios vermelhos levam o positivo e fios pretos levam o negativo. Nunca inverta.

---

## Bateria

| Característica | Detalhe |
|----------------|---------|
| Tipo | Chumbo-ácido selada (SLA), 12 V |
| Função | Única fonte de energia do robô durante a partida |
| Conexão | Conector Anderson, que só encaixa de um jeito |

Pontos de atenção:

- Bateria fraca causa reinício do roboRIO e perda de comunicação (brownout).
- Meça a tensão antes de cada partida e troque a bateria quando estiver baixa.
- Nunca deixe uma bateria em curto: ela fornece corrente suficiente para derreter fios e causar incêndio.
- Prenda bem a bateria na estrutura. Uma bateria solta é perigosa.

---

## Disjuntor principal

É a chave geral do robô. Fica entre a bateria e o distribuidor.

- Em geral é de **120 A**.
- Serve como botão de liga e desliga e também como proteção contra sobrecarga.
- Precisa estar em um lugar de fácil acesso, para desligar o robô rapidamente em caso de emergência.

---

## Distribuidor de energia (PDH ou PDP)

Recebe a energia da bateria e divide em vários canais protegidos.

| Modelo | Fabricante |
|--------|------------|
| **PDH** (Power Distribution Hub) | REV Robotics |
| **PDP** (Power Distribution Panel) | CTRE |

Como funciona:

- Cada canal tem um **disjuntor ou fusível** próprio, escolhido de acordo com o que está ligado nele.
- Motores maiores costumam usar canais de **40 A**, e componentes menores usam canais de corrente mais baixa.
- Se um componente puxar corrente demais, só o disjuntor dele abre, e o resto do robô continua funcionando.
- Dá para ler a corrente de cada canal pelo código, o que ajuda a descobrir motores forçando demais.

> Cada tipo de componente tem uma regra de fusível e de bitola de fio. Consulte
> sempre o manual de regras da temporada, porque os limites mudam.

---

## roboRIO

É o **cérebro** do robô. É um computador que roda o código que você escreve.

O que ele faz:

- Executa o programa (`Robot.java` e o resto do projeto).
- Recebe os comandos do piloto, vindos da Driver Station.
- Lê sensores e envia comandos para as controladoras.
- Registra dados e envia informações para o computador (Shuffleboard, Glass, etc.).

Portas e conexões principais:

| Conexão | Para que serve |
|---------|----------------|
| Alimentação | Vem do distribuidor de energia. |
| Ethernet | Liga ao rádio e permite comunicação e carregamento do código. |
| USB | Para câmeras, pendrives e conexão direta com o computador. |
| CAN | Barramento que liga controladoras e outros dispositivos. |
| DIO, Analog, PWM, Relay | Portas para sensores simples e controladoras mais antigas. |

---

## Rádio

É o componente que faz a **comunicação sem fio** entre o robô e a Driver Station.

- Fica ligado ao roboRIO por cabo Ethernet.
- Cria a rede Wi-Fi da partida, que conecta o computador do piloto ao robô.
- Precisa ser configurado com o número da equipe antes de usar.
- Deve ser alimentado por um canal estável do distribuidor de energia, sem ser desligado junto com motores.

Dica: em competição, a maior parte dos problemas de "robô não conecta" vem de cabo Ethernet mal encaixado ou rádio mal configurado.

---

## Motores

Os motores transformam energia elétrica em movimento. Alguns tipos comuns:

| Motor | Fabricante | Observação |
|-------|------------|------------|
| **NEO** | REV | Brushless, muito usado em bases e mecanismos. |
| **NEO 550** | REV | Menor e mais rápido, bom para mecanismos leves. |
| **Falcon 500** | CTRE | Brushless com controladora integrada (modelo mais antigo). |
| **Kraken X60** | CTRE | Brushless com controladora integrada, mais potente. |
| **CIM / MiniCIM** | Vários | Com escovas (brushed), muito comuns em robôs mais antigos. |

Brushed e brushless:

- **Brushed** (com escovas): mais simples, mas desgasta com o tempo.
- **Brushless** (sem escovas): mais eficiente e durável, mas precisa de uma controladora própria para brushless.

Os motores quase sempre trabalham junto com uma **caixa de redução**, que troca velocidade por força.

---

## Controladoras de motor

O roboRIO não liga os motores diretamente. Ele manda um comando para uma **controladora**, que regula a energia entregue ao motor.

| Controladora | Fabricante | Usada com |
|--------------|------------|-----------|
| **Spark MAX** | REV | NEO e NEO 550 |
| **Spark Flex** | REV | NEO Vortex |
| **Talon FX** | CTRE | Falcon 500 e Kraken (integrada ao motor) |
| **Talon SRX** | CTRE | Motores brushed e brushless |
| **Victor SPX** | CTRE | Motores brushed |

Formas de comunicação:

- **CAN:** a controladora tem um ID e recebe comandos pelo barramento. É o mais comum hoje, porque permite ler dados do motor e usar controle em malha fechada.
- **PWM:** um sinal simples ligado direto ao roboRIO. Mais antigo e com menos recursos.

Cada controladora tem LEDs que indicam o estado dela, como sentido de giro, falha ou falta de comunicação. Aprenda o significado das cores no manual do fabricante.

---

## Barramento CAN

É a "rede" que liga o roboRIO a controladoras, distribuidor de energia, giroscópio e outros dispositivos usando só **dois fios**.

| Fio | Cor |
|-----|-----|
| CAN High | Amarelo |
| CAN Low | Verde |

Regras importantes:

- Os dispositivos são ligados **em cadeia (daisy chain)**, um depois do outro, não em estrela.
- A cadeia começa no roboRIO e termina no último dispositivo.
- Cada dispositivo precisa de um **ID único**. Dois dispositivos com o mesmo ID causam comportamentos estranhos.
- As pontas do barramento precisam de **terminação** (resistor de 120 ohms). O roboRIO já tem uma, e o último dispositivo da cadeia precisa fechar a outra.
- Fios soltos ou emendas ruins são a causa mais comum de falhas intermitentes.

---

## Sensores

Os sensores informam ao código o que o robô está sentindo.

| Sensor | O que mede | Exemplo de uso |
|--------|-----------|----------------|
| **Encoder** | Rotação de um eixo ou motor | Saber a distância percorrida ou a posição de um braço. |
| **Giroscópio (IMU)** | Ângulo e rotação do robô | Andar reto e saber para onde o robô está virado (NavX, Pigeon). |
| **Limit switch** | Se algo encostou em um ponto | Parar um elevador no fim do curso. |
| **Beam break** | Se um feixe de luz foi cortado | Detectar uma peça dentro do intake. |
| **Câmera** | Imagem do ambiente | Visão computacional, como seguir um alvo (Limelight, PhotonVision). |
| **Sensor de distância** | Distância até um objeto | Ultrassônico ou laser (time of flight). |

Encoders podem ser:

- **Relativos:** medem quanto o eixo girou desde que o robô ligou. Perdem a referência ao desligar.
- **Absolutos:** sabem a posição exata do eixo, mesmo depois de desligar e ligar.

---

## Pneumática

Alguns robôs usam **ar comprimido** para movimentar mecanismos, como garras, travas e expansores.

| Componente | Função |
|------------|--------|
| **Compressor** | Gera o ar comprimido. |
| **Módulo pneumático (PCM ou PH)** | Controla o compressor e os solenoides pelo código. |
| **Reservatório** | Armazena o ar. |
| **Regulador** | Reduz a pressão para o nível de trabalho. |
| **Solenoide (válvula)** | Abre e fecha o caminho do ar. |
| **Cilindro** | Recebe o ar e se move, empurrando ou puxando. |
| **Manômetro** | Mostra a pressão do sistema. |

Pontos de atenção:

- Sempre respeite os limites de pressão do manual de regras.
- Nunca solte conexões com o sistema pressurizado.
- Use óculos de proteção ao trabalhar com ar comprimido.

---

## Luz de sinalização do robô (RSL)

É uma luz laranja obrigatória que indica o estado do robô:

| Estado da luz | Significado |
|---------------|-------------|
| **Acesa fixa** | Robô ligado e desabilitado. |
| **Piscando** | Robô habilitado. |
| **Apagada** | Robô sem energia ou sem o roboRIO funcionando. |

Ela serve principalmente por segurança: quem está perto do robô vê quando ele pode se mover.

---

## Como tudo se conecta

```mermaid
flowchart TD
    BAT[Bateria 12 V] --> MB[Disjuntor principal]
    MB --> PD[Distribuidor de energia]
    PD --> RIO[roboRIO]
    PD --> RAD[Radio]
    PD --> MC[Controladoras de motor]
    PD --> PNE[Modulo pneumatico]
    MC --> MOT[Motores]
    RIO -->|Ethernet| RAD
    RIO -->|CAN| MC
    RIO -->|CAN| PD
    RIO -->|CAN| PNE
    RIO -->|CAN ou USB| SEN[Sensores]
    RAD -.->|Wi-Fi| DS[Driver Station]
```

Passo a passo:

1. A bateria alimenta o disjuntor principal e, em seguida, o distribuidor de energia.
2. O distribuidor alimenta o roboRIO, o rádio e as controladoras.
3. O piloto envia comandos pela Driver Station, que chegam ao robô pelo rádio.
4. O roboRIO roda o código e manda comandos às controladoras pelo CAN.
5. As controladoras acionam os motores.
6. Os sensores devolvem informações ao roboRIO, e o código usa isso para decidir o próximo comando.

---

## Como os componentes aparecem no código

Cada componente físico vira um **objeto** no código, normalmente dentro de um subsistema. O ID ou a porta ficam no `Constants.java`:

```java
public final class Constants {
  public static class MotoresConstants {
    // IDs CAN das controladoras (precisam ser unicos no barramento)
    public static final int kMotorEsquerdoId = 1;
    public static final int kMotorDireitoId = 2;
  }

  public static class SensoresConstants {
    // Porta digital do roboRIO onde o limit switch esta ligado
    public static final int kLimitSwitchPorta = 0;
  }
}
```

Relação entre o mundo físico e o código:

| No robô | No código |
|---------|-----------|
| Motor com controladora | Objeto de motor dentro do subsistema, criado com o ID CAN. |
| Encoder | Objeto de encoder, lido no `periodic()` do subsistema. |
| Limit switch | Objeto de entrada digital, criado com a porta do roboRIO. |
| Solenoide | Objeto de solenoide, criado com o canal do módulo pneumático. |
| Giroscópio | Objeto de IMU, normalmente no subsistema da base. |

> As bibliotecas de cada fabricante (REV, CTRE, etc.) são instaladas como
> **vendordeps**. Os nomes das classes mudam entre versões, então confira a
> documentação da versão que você usa.

---

## Dicas para começar

- **Etiquete tudo:** anote o ID CAN de cada controladora e cole uma etiqueta no próprio dispositivo.
- **Mantenha uma tabela de IDs:** um documento com "ID, dispositivo, mecanismo" evita muita dor de cabeça.
- **Confira conectores antes de cada partida:** Anderson, WAGO e Ethernet mal encaixados causam a maioria das falhas.
- **Teste os motores com o robô no suporte:** com as rodas no ar, um erro de sentido ou de ID não faz o robô sair correndo.
- **Observe os LEDs:** controladoras, roboRIO e rádio indicam o estado deles por cor.
- **Monitore a bateria:** use o painel da Driver Station para ver a tensão durante os testes.
- **Passe o fio com folga:** fios esticados soltam em impactos e vibrações.

---

## Referências

- [Documentação oficial da WPILib](https://docs.wpilib.org)
- Manual de regras da temporada atual do FRC
- Documentação dos fabricantes: REV Robotics e CTRE
