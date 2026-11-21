# 04 --- Movimentação do Robô

## Objetivo deste capítulo

Neste capítulo, vamos entender como um robô da FIRST Robotics
Competition (FRC) se movimenta, quais são os principais sistemas de
tração e como os comandos do piloto são transformados em movimento.

A ideia é apresentar os fundamentos que podem ser aplicados em
diferentes robôs e temporadas. Os exemplos de código são ilustrativos e
podem precisar de adaptações conforme a versão da WPILib, o hardware e a
arquitetura do projeto.

> **Importante:** este capítulo apresenta os conceitos gerais de
> movimentação. O funcionamento detalhado do Swerve Drive será estudado
> no [Capítulo 05 --- Swerve Drive](05-swerve-drive.md).

------------------------------------------------------------------------

## 1. O que é o sistema de movimentação?

O sistema de movimentação, também chamado de *drivetrain*, é o conjunto
de componentes responsáveis por deslocar o robô pelo campo.

Ele normalmente envolve:

-   **Motores:** fornecem a força necessária para movimentar o robô.
-   **Redutores e transmissões:** ajustam a relação entre velocidade e
    torque.
-   **Rodas:** fazem o contato com o chão e transformam a rotação dos
    motores em deslocamento.
-   **Controladores de motor:** recebem comandos e controlam a potência
    aplicada aos motores.
-   **Sensores:** podem medir velocidade, distância percorrida e
    orientação do robô.
-   **Código de controle:** interpreta os comandos do piloto ou do modo
    autônomo e define como o drivetrain deve agir.

O sistema de movimentação precisa ser pensado em conjunto com a
mecânica, a elétrica e a programação. Um bom controle por software não
compensa, por exemplo, uma transmissão mal dimensionada ou uma roda sem
tração suficiente.

## 2. Principais tipos de drivetrain

Existem diferentes maneiras de construir um sistema de movimentação.
Cada uma oferece vantagens e limitações.

### 2.1 Tank Drive / Differential Drive

`<em>`{=html}Tank Drive`</em>`{=html}, também conhecido como
*Differential Drive*, utiliza dois lados de tração independentes: um
lado esquerdo e um lado direito.

-   Para andar para frente, os dois lados giram na mesma direção e com
    velocidades semelhantes.
-   Para virar, os lados giram com velocidades diferentes.
-   Para girar aproximadamente no próprio eixo, os lados giram em
    sentidos opostos.

**Vantagens:** - Construção e programação relativamente simples. - Boa
eficiência em deslocamentos para frente e para trás. - É um sistema
bastante útil para aprender os fundamentos de controle de drivetrain.

**Limitações:** - Não consegue se deslocar lateralmente sem realizar uma
curva. - Para mudar a direção do movimento, o robô precisa alterar sua
orientação.

### 2.2 Mecanum Drive

O Mecanum Drive utiliza rodas especiais com roletes inclinados. A
combinação das forças produzidas pelas quatro rodas permite que o robô
se movimente em diferentes direções sem precisar girar o chassi
primeiro.

Ele pode realizar movimentos: - Para frente e para trás. - Para os
lados. - Na diagonal. - De rotação. - De translação e rotação ao mesmo
tempo.

**Vantagens:** - Permite movimentação lateral. - Facilita ajustes de
posicionamento em espaços apertados. - Pode combinar deslocamento e
rotação.

**Limitações:** - Depende bastante da qualidade do contato das rodas com
o chão. - Pode perder eficiência em superfícies irregulares ou com pouca
aderência. - Exige controle coordenado das quatro rodas.

### 2.3 Swerve Drive

No Swerve Drive, cada módulo possui uma roda que pode girar para
fornecer tração e um mecanismo que muda a direção para a qual essa roda
aponta.

Isso permite que o robô se desloque em qualquer direção no plano do
campo e também gire enquanto se desloca.

**Vantagens:** - Grande liberdade de movimentação. - Pode se deslocar
lateralmente sem girar o chassi. - Permite combinar translação e rotação
com bastante flexibilidade.

**Limitações:** - Maior complexidade mecânica e de programação. - Exige
sensores e controle preciso do ângulo dos módulos. - Normalmente demanda
mais configuração, calibração e manutenção.

O Swerve será explicado em profundidade no capítulo seguinte.

## 3. Eixos de movimentação

Para controlar um robô, é útil representar seu movimento usando eixos.

Em um robô que se movimenta sobre o chão, normalmente consideramos três
componentes:

  -----------------------------------------------------------------------
  Componente              Significado             Exemplo
  ----------------------- ----------------------- -----------------------
  X                       Movimento para frente   Avançar em direção a
                          ou para trás            uma peça

  Y                       Movimento lateral       Deslocar-se para a
                                                  esquerda ou direita

  Rotação em Z            Giro em torno do eixo   Girar o robô para
                          vertical                apontar para um alvo
  -----------------------------------------------------------------------

Na programação, é comum encontrar nomes como:

-   `vx`: velocidade ao longo do eixo X.
-   `vy`: velocidade ao longo do eixo Y.
-   `omega`: velocidade angular, ou seja, a velocidade de rotação.

As convenções de sinal e a orientação dos eixos dependem do sistema de
coordenadas utilizado. Na WPILib, é importante seguir as convenções
documentadas para evitar inverter movimentos ou sinais de rotação.

## 4. Robot Relative e Field Relative

Uma distinção importante no controle de movimentação é o referencial
usado para interpretar os comandos.

### 4.1 Robot Relative

No controle *Robot Relative*, as direções são interpretadas em relação
ao próprio robô.

Por exemplo, se o comando for "andar para frente", o robô se deslocará
para a direção em que sua parte frontal estiver apontando naquele
momento.

Se o robô girar, a direção associada ao comando também gira junto com
ele.

### 4.2 Field Relative

No controle *Field Relative*, as direções são interpretadas em relação
ao campo, e não à orientação atual do robô.

Por exemplo, se o piloto mandar o robô andar em direção ao lado norte do
campo, ele continuará se deslocando nessa direção mesmo que o chassi
esteja girado.

Para isso, o código precisa conhecer a orientação do robô. Essa
informação geralmente vem de um giroscópio ou de um sensor de
orientação, como um Pigeon ou navX, dependendo do hardware utilizado.

### 4.3 Comparação

  -----------------------------------------------------------------------
  Situação                Robot Relative          Field Relative
  ----------------------- ----------------------- -----------------------
  Robô gira 90°           Os comandos acompanham  Os comandos continuam
                          a nova orientação do    alinhados ao campo
                          robô                    

  Referência dos eixos    Robô                    Campo

  Informação de           Não é obrigatória para  Necessária para
  orientação              interpretar o comando   transformar os comandos
                          básico                  

  Uso comum               Controle simples e      Direção mais intuitiva
                          testes                  para o piloto
  -----------------------------------------------------------------------

A conversão entre esses referenciais é uma transformação de coordenadas.
A WPILib oferece ferramentas para trabalhar com essa transformação; não
é necessário implementar toda a matemática manualmente em projetos que
usam as classes apropriadas.

## 5. Controle por joystick

Durante o período de *Teleoperated* (Teleop), o piloto controla o robô
por meio de um controle conectado ao Driver Station.

A programação lê os eixos do controle e transforma seus valores em
comandos para o drivetrain.

Um exemplo simples de leitura usando a classe `XboxController`:

``` java
import edu.wpi.first.wpilibj.XboxController;

public class DriverInput {
    private final XboxController controller = new XboxController(0);

    public double getForward() {
        return -controller.getLeftY();
    }

    public double getRotation() {
        return -controller.getRightX();
    }
}
```

Neste exemplo:

-   `getLeftY()` lê o eixo vertical do analógico esquerdo.
-   `getRightX()` lê o eixo horizontal do analógico direito.
-   O sinal negativo inverte a direção do valor lido.

A inversão é comum porque a orientação dos eixos do controle pode não
corresponder à convenção de movimento desejada. Sempre teste os sentidos
na prática.

### 5.1 Faixa dos valores

Os eixos analógicos normalmente fornecem valores próximos de `-1.0` a
`1.0`.

  Valor    Interpretação típica
  -------- ----------------------
  `-1.0`   Um extremo do eixo
  `0.0`    Centro do analógico
  `1.0`    Extremo oposto

O significado de cada extremo depende do eixo e da convenção adotada no
código.

### 5.2 Deadband

Analógicos podem apresentar pequenas variações mesmo quando o piloto não
está tocando neles. Isso pode fazer o robô se movimentar sem intenção.

A *deadband* define uma região próxima de zero em que os valores são
tratados como zero.

A WPILib oferece a classe `MathUtil` para aplicar essa zona morta:

``` java
import edu.wpi.first.math.MathUtil;

double forward = -controller.getLeftY();
forward = MathUtil.applyDeadband(forward, 0.08);
```

Nesse exemplo, valores próximos do centro dentro da faixa definida são
eliminados. O valor de `0.08` é apenas ilustrativo: a deadband deve ser
ajustada e testada com o controle e o robô reais.

## 6. Velocidade, aceleração e tração

Esses conceitos são relacionados, mas não significam a mesma coisa.

### 6.1 Velocidade linear

É a rapidez com que o robô muda de posição. Pode ser expressa em metros
por segundo (`m/s`).

### 6.2 Velocidade angular

É a rapidez com que o robô gira. Pode ser expressa em radianos por
segundo (`rad/s`) ou graus por segundo (`°/s`).

### 6.3 Aceleração

É a taxa de variação da velocidade ao longo do tempo. Uma aceleração
elevada faz a velocidade mudar rapidamente.

### 6.4 Tração

É a capacidade das rodas de transmitir força ao chão sem escorregar
excessivamente. A tração depende, entre outros fatores, do material das
rodas, da distribuição de peso e da superfície do campo.

### 6.5 Limitação de velocidade e rampas

Em alguns projetos, é desejável limitar a velocidade máxima ou suavizar
a mudança dos comandos.

Uma rampa de saída (*ramp rate*) limita a rapidez com que o comando
enviado ao motor pode mudar. Ela não é exatamente um controle de
aceleração física do robô: o resultado real também depende da massa, da
transmissão, da tração e da carga.

Limites e rampas podem ajudar a reduzir movimentos bruscos, mas precisam
ser ajustados para não deixar o robô lento demais durante a partida.

## 7. Como o comando vira movimento?

O caminho geral de um comando de movimentação é:

1.  O piloto movimenta um analógico ou botão.
2.  O código lê os valores do controle.
3.  O programa aplica ajustes, como inversão, deadband e limitação de
    velocidade.
4.  O sistema de controle interpreta os comandos conforme o tipo de
    drivetrain.
5.  Os comandos são convertidos em saídas para os motores.
6.  Os motores movimentam as rodas e o robô se desloca.

Em um sistema simples, como o Differential Drive, os comandos podem ser
combinados para definir a velocidade dos lados esquerdo e direito.

Em sistemas com movimentação lateral, como Mecanum e Swerve, o controle
precisa combinar os componentes de movimento nos diferentes eixos.

A matemática e as classes usadas nessa conversão dependem do drivetrain.
Por isso, é importante estudar o sistema específico antes de implementar
o controle.

## 8. Movimentação no Teleop e no Autônomo

O drivetrain pode ser controlado de formas diferentes durante uma
partida.

### Teleoperated

No Teleop, o piloto envia comandos em tempo real. A programação
interpreta os controles e movimenta o robô.

O código deve priorizar: - Resposta previsível aos comandos. - Controle
suave. - Limites seguros de velocidade. - Facilidade para o piloto
corrigir a trajetória.

### Autonomous

No Autônomo, o robô executa uma sequência programada sem comandos
diretos do piloto.

O programa pode definir trajetórias, velocidades, posições e rotações
desejadas. Para isso, pode utilizar sensores, encoders, giroscópios e
sistemas de odometria.

A odometria e a estimativa de posição serão abordadas no [Capítulo 07
--- Odometria](07-odometria.md).

## 9. Boas práticas de teste

Antes de levar o robô para uma partida, teste o sistema de movimentação
de forma gradual.

-   Confirme se cada motor está ligado ao controlador correto.
-   Verifique se os motores estão girando no sentido esperado.
-   Teste um comando por vez: frente, trás, esquerda, direita e rotação,
    quando aplicável.
-   Confira se os eixos do controle correspondem aos movimentos
    esperados.
-   Ajuste a deadband para evitar movimentos involuntários.
-   Comece com limites de velocidade conservadores.
-   Observe ruídos, aquecimento, vibrações e perda de tração.
-   Faça testes em uma área segura e mantenha uma forma rápida de
    desabilitar o robô.
-   Registre as alterações de configuração e os resultados dos testes.

Nunca coloque mãos ou objetos próximos a rodas, engrenagens ou
mecanismos enquanto o robô estiver habilitado.

## 10. Resumo

O sistema de movimentação é responsável por transformar comandos em
deslocamento do robô. Para programá-lo corretamente, é necessário
compreender o tipo de drivetrain, os eixos de movimento, os referenciais
de coordenadas e a relação entre velocidade, aceleração e tração.

Os principais pontos deste capítulo são:

-   O drivetrain reúne os componentes mecânicos, elétricos e de software
    responsáveis pelo movimento.
-   Differential, Mecanum e Swerve são sistemas com características
    diferentes.
-   Os comandos podem representar movimento nos eixos X e Y e rotação em
    Z.
-   Robot Relative usa a orientação do robô como referência; Field
    Relative usa a orientação do campo.
-   Joysticks fornecem valores que precisam ser interpretados e tratados
    pelo código.
-   Testes graduais são essenciais para obter um robô previsível e
    seguro.

------------------------------------------------------------------------

## Referências para estudo

-   [WPILib Documentation](https://docs.wpilib.org/)
-   [WPILib --- Robot
    Drive](https://docs.wpilib.org/en/stable/docs/software/hardware-apis/motors/wpi-drive-classes.html)
-   [WPILib --- Coordinate
    Systems](https://docs.wpilib.org/en/stable/docs/software/basic-programming/coordinate-system.html)
-   [WPILib API ---
    XboxController](https://github.wpilib.org/allwpilib/docs/release/java/edu/wpi/first/wpilibj/XboxController.html)
-   [WPILib API ---
    MathUtil](https://github.wpilib.org/allwpilib/docs/release/java/edu/wpi/first/math/MathUtil.html)

> **Nota sobre versões:** a documentação da WPILib é atualizada ao longo
> do tempo. Confira a documentação correspondente à versão instalada no
> projeto antes de copiar exemplos ou depender de uma API específica.
