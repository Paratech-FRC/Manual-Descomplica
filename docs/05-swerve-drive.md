# 05 --- Swerve Drive

## 1. Introdução ao Swerve Drive

O Swerve Drive é um sistema de movimentação utilizado em robôs da FIRST
Robotics Competition (FRC). Diferentemente dos sistemas tradicionais,
ele permite que o robô se desloque em diferentes direções sem precisar
alterar a orientação de sua estrutura.

Esse sistema utiliza quatro módulos independentes, cada um com
capacidade de controlar a velocidade e o ângulo de sua roda. Dessa
forma, o robô consegue realizar movimentos laterais, diagonais, rotações
e deslocamentos combinados.

Na PARATECH FRC, utilizamos a biblioteca YAGSL para facilitar a
implementação e o controle do sistema Swerve.

## 2. Como funciona o Swerve Drive?

O sistema é composto por quatro módulos, normalmente posicionados nas
extremidades do chassi:

-   **Front Left:** módulo dianteiro esquerdo.
-   **Front Right:** módulo dianteiro direito.
-   **Back Left:** módulo traseiro esquerdo.
-   **Back Right:** módulo traseiro direito.

Cada módulo possui componentes responsáveis por duas funções principais:

-   **Drive Motor:** controla a velocidade de rotação da roda,
    permitindo o deslocamento do robô.
-   **Angle Motor:** controla a direção para a qual a roda aponta.

Além desses componentes, os módulos utilizam encoders para identificar
sua posição angular, enquanto um giroscópio fornece informações sobre a
orientação do robô.

## 3. Estrutura da programação

A programação do Swerve Drive pode ser organizada em diferentes partes:

1.  **Arquivos JSON:** armazenam as configurações do sistema e dos
    componentes.
2.  **SwerveSubsystem:** responsável por inicializar e controlar o
    sistema de movimentação.
3.  **RobotContainer:** organiza os controles e associa os comandos às
    funcionalidades do robô.
4.  **YAGSL:** biblioteca que facilita a comunicação entre a programação
    e os módulos Swerve.

Essa organização permite separar as configurações físicas do robô da
lógica responsável por controlar seus movimentos.

## 4. Arquivos JSON da YAGSL

A YAGSL utiliza arquivos JSON para armazenar configurações necessárias
ao funcionamento do Swerve Drive.

Esses arquivos permitem informar características dos motores, encoders,
módulos, controladores e outras propriedades utilizadas pela biblioteca.

Normalmente, os arquivos ficam organizados dentro da pasta:

`src/main/deploy/swerve/`

A organização pode variar conforme a estrutura escolhida para o projeto.

### 4.1. swervedrive.json

O arquivo `swervedrive.json` reúne configurações gerais do sistema
Swerve, como informações relacionadas ao sensor de orientação, à
organização dos módulos e aos parâmetros gerais de funcionamento.

Exemplo conceitual:

``` json
{
  "imu": {
    "type": "TIPO DO SENSOR",
    "id": "CAN ID DO SENSOR"
  },
  "modules": {
    "frontleft": "ARQUIVO DO MODULO DIANTEIRO ESQUERDO",
    "frontright": "ARQUIVO DO MODULO DIANTEIRO DIREITO",
    "backleft": "ARQUIVO DO MODULO TRASEIRO ESQUERDO",
    "backright": "ARQUIVO DO MODULO TRASEIRO DIREITO"
  },
  "maximumSpeed": "VELOCIDADE MAXIMA"
}
```

**Entendendo as propriedades:**

-   `imu`: identifica o sensor responsável por fornecer informações de
    orientação do robô.
-   `type`: representa o tipo de sensor utilizado.
-   `id`: identifica o dispositivo na rede CAN.
-   `modules`: representa a organização dos quatro módulos do Swerve.
-   `maximumSpeed`: representa a velocidade máxima configurada para o
    sistema.

**Importância:** esse arquivo reúne informações gerais utilizadas na
inicialização do sistema de movimentação.

### 4.2. physicalproperties.json

O arquivo `physicalproperties.json` armazena informações relacionadas às
características físicas e mecânicas do sistema Swerve. Essas
configurações permitem que a YAGSL realize cálculos considerando as
propriedades da transmissão, das rodas e dos motores utilizados no robô.

Exemplo de estrutura:

``` json
{
  "conversionFactors": {
    "angle": {
      "gearRatio": "RELAÇÃO DE TRANSMISSÃO"
    },
    "drive": {
      "diameter": "DIÂMETRO DA RODA",
      "gearRatio": "RELAÇÃO DE TRANSMISSÃO"
    }
  },
  "currentLimit": {
    "drive": "LIMITE DE CORRENTE DA TRAÇÃO",
    "angle": "LIMITE DE CORRENTE DA DIREÇÃO"
  },
  "rampRate": {
    "drive": "TEMPO DE RAMPA DA TRAÇÃO",
    "angle": "TEMPO DE RAMPA DA DIREÇÃO"
  },
  "wheelGripCoefficientOfFriction": "COEFICIENTE DE ATRITO",
  "optimalVoltage": "TENSÃO DE REFERÊNCIA"
}
```

**Entendendo as propriedades:**

-   `conversionFactors`: reúne os fatores de conversão utilizados para
    transformar as rotações dos motores em medidas de movimentação.

    -   `angle.gearRatio`: representa a relação de transmissão do
        sistema responsável por direcionar as rodas.
    -   `drive.diameter`: representa o diâmetro das rodas, utilizado nos
        cálculos de deslocamento.
    -   `drive.gearRatio`: representa a relação de transmissão do
        sistema de tração.

-   `currentLimit`: define os limites de corrente dos motores.

    -   `drive`: determina o limite de corrente do motor de tração.
    -   `angle`: determina o limite de corrente do motor de direção.

-   `rampRate`: configura a aceleração gradual dos motores, evitando
    mudanças muito bruscas na saída.

    -   `drive`: controla a rampa de aceleração da tração.
    -   `angle`: controla a rampa de aceleração da direção.

-   `wheelGripCoefficientOfFriction`: representa o coeficiente de atrito
    entre as rodas e a superfície, sendo utilizado nos cálculos
    relacionados à aderência.

-   `optimalVoltage`: define a tensão de referência utilizada pela
    configuração do sistema.

**Importância:** esse arquivo permite que a YAGSL considere as
características físicas e mecânicas do robô durante os cálculos de
movimentação.

### 4.3. controllerproperties.json

O arquivo `controllerproperties.json` reúne configurações relacionadas
aos controladores utilizados pelos motores de tração e direção.

Esses parâmetros permitem ajustar como os motores respondem aos comandos
enviados pela programação.

Exemplo conceitual:

``` json
{
  "angle": {
    "p": "GANHO PROPORCIONAL",
    "i": "GANHO INTEGRAL",
    "d": "GANHO DERIVATIVO"
  },
  "drive": {
    "p": "GANHO PROPORCIONAL",
    "i": "GANHO INTEGRAL",
    "d": "GANHO DERIVATIVO"
  }
}
```

**Entendendo as propriedades:**

-   `angle`: representa os parâmetros de controle relacionados à direção
    dos módulos.
-   `drive`: representa os parâmetros relacionados à tração.
-   `p`: ganho proporcional, responsável por reagir ao erro atual.
-   `i`: ganho integral, responsável por considerar o acúmulo de erros
    ao longo do tempo.
-   `d`: ganho derivativo, responsável por considerar a variação do
    erro.

Esses parâmetros fazem parte do controle PID, utilizado para ajustar a
resposta dos motores.

**Importância:** uma configuração inadequada pode provocar movimentos
imprecisos, oscilações ou respostas lentas dos módulos.

### 4.4. Arquivos individuais dos módulos

Cada módulo Swerve possui seu próprio arquivo JSON, responsável por
armazenar informações específicas de seus componentes.

Normalmente, são utilizados arquivos correspondentes aos quatro módulos:

-   `frontleft.json`
-   `frontright.json`
-   `backleft.json`
-   `backright.json`

Exemplo conceitual:

``` json
{
  "drive": {
    "type": "TIPO DO CONTROLADOR",
    "id": "CAN ID DA TRAÇÃO"
  },
  "angle": {
    "type": "TIPO DO CONTROLADOR",
    "id": "CAN ID DA DIREÇÃO"
  },
  "encoder": {
    "type": "TIPO DO ENCODER",
    "id": "CAN ID DO ENCODER",
    "offset": "OFFSET ANGULAR"
  },
  "location": {
    "front": "POSIÇÃO NO EIXO FRONTAL",
    "left": "POSIÇÃO NO EIXO LATERAL"
  }
}
```

**Entendendo as propriedades:**

-   `drive`: identifica o controlador responsável pelo motor de tração.
-   `angle`: identifica o controlador responsável pelo motor de direção.
-   `encoder`: apresenta as informações do encoder utilizado pelo
    módulo.
-   `id`: identifica o dispositivo na rede CAN.
-   `offset`: representa a correção angular utilizada para alinhar a
    leitura do encoder com a posição real da roda.
-   `location`: representa a posição física do módulo em relação ao
    centro do robô.

Cada módulo possui uma posição diferente no chassi e pode utilizar
identificadores próprios para seus dispositivos.

**Importância:** esses arquivos permitem que a YAGSL reconheça
individualmente os módulos e saiba como controlar cada um deles.

### 4.5. Como os arquivos se relacionam?

Os arquivos JSON trabalham em conjunto para fornecer à YAGSL as
informações necessárias para inicializar e controlar o sistema.

De maneira simplificada:

1.  `swervedrive.json`: reúne informações gerais do sistema.
2.  `physicalproperties.json`: apresenta características físicas e
    mecânicas do robô.
3.  `controllerproperties.json`: reúne parâmetros dos controladores.
4.  Arquivos individuais: apresentam as configurações específicas de
    cada módulo.

Com essas informações, a biblioteca consegue organizar os componentes e
realizar os cálculos necessários para o funcionamento do Swerve.

**Observação:** os exemplos JSON apresentados são modelos didáticos. Os
nomes das propriedades e a estrutura precisam corresponder ao formato
exigido pela versão da YAGSL instalada. Os textos entre aspas são
marcadores explicativos e não devem ser utilizados como valores reais de
configuração.

## 5. Criando o SwerveSubsystem

O `SwerveSubsystem` é uma classe responsável por inicializar e controlar
o sistema de movimentação do robô.

É nela que podemos criar o objeto principal da YAGSL, carregar as
configurações dos arquivos JSON e disponibilizar métodos para controlar
o deslocamento.

Exemplo ilustrativo:

``` java
package frc.robot.subsystems;

import java.io.File;

import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import swervelib.SwerveDrive;
import swervelib.parser.SwerveParser;

public class SwerveSubsystem extends SubsystemBase {

    private final SwerveDrive swerveDrive;

    public SwerveSubsystem() {

        File directory = new File(
            Filesystem.getDeployDirectory(),
            "swerve/NOME_DA_CONFIGURACAO"
        );

        swerveDrive = new SwerveParser(directory)
            .createSwerveDrive(VELOCIDADE_MAXIMA);
    }
}
```

**Entendendo o código:**

-   `SwerveSubsystem`: define a classe responsável pelo sistema de
    movimentação.
-   `SubsystemBase`: classe do WPILib utilizada para criar subsistemas.
-   `SwerveDrive`: representa o objeto principal de controle do Swerve
    na YAGSL.
-   `SwerveParser`: realiza a leitura das configurações dos arquivos
    JSON.
-   `Filesystem.getDeployDirectory()`: permite acessar a pasta `deploy`
    do projeto.
-   `createSwerveDrive()`: cria o sistema de movimentação utilizando os
    parâmetros fornecidos.

O caminho e a velocidade máxima devem corresponder à configuração real
do robô.

## 6. ChassisSpeeds

O `ChassisSpeeds` é uma classe do WPILib utilizada para representar as
velocidades desejadas para o chassi do robô.

Ela trabalha com três valores principais:

-   `vx`: velocidade no eixo X.
-   `vy`: velocidade no eixo Y.
-   `omega`: velocidade de rotação.

Exemplo:

``` java
ChassisSpeeds speeds = new ChassisSpeeds(
    velocidadeX,
    velocidadeY,
    velocidadeRotacao
);
```

O `ChassisSpeeds` não controla diretamente os motores. Ele apenas
representa as velocidades desejadas, que posteriormente são utilizadas
pelos cálculos do sistema Swerve.

## 7. Robot-Centric e Field-Centric

Existem duas formas principais de interpretar os comandos de
movimentação de um robô Swerve.

### 7.1. Robot-Centric

No modo Robot-Centric, os movimentos são calculados com base na
orientação atual do próprio robô.

Por exemplo, ao pressionar o joystick para frente, o robô se deslocará
em direção à sua própria parte frontal, independentemente de sua
orientação na arena.

Exemplo:

``` java
ChassisSpeeds speeds = new ChassisSpeeds(
    velocidadeX,
    velocidadeY,
    velocidadeRotacao
);
```

### 7.2. Field-Centric

No modo Field-Centric, os movimentos são calculados com base na
orientação do campo.

Assim, ao pressionar o joystick para frente, o robô se deslocará na
direção frontal da arena, mesmo que esteja apontado para outra direção.

Esse funcionamento depende de um giroscópio corretamente configurado e
calibrado.

Exemplo:

``` java
ChassisSpeeds speeds = ChassisSpeeds.fromFieldRelativeSpeeds(
    velocidadeX,
    velocidadeY,
    velocidadeRotacao,
    gyro.getRotation2d()
);
```

O método `fromFieldRelativeSpeeds()` utiliza a orientação do giroscópio
para converter as velocidades relativas ao campo em velocidades
relativas ao robô.

## 8. SwerveDriveKinematics

A classe `SwerveDriveKinematics` pertence ao WPILib e é responsável por
calcular como cada módulo deve se movimentar para produzir a velocidade
desejada para o chassi.

Para realizar esses cálculos, ela precisa conhecer a posição física de
cada módulo em relação ao centro do robô.

Exemplo:

``` java
private final SwerveDriveKinematics kinematics =
    new SwerveDriveKinematics(

        new Translation2d(
            POSICAO_X_FRONT_LEFT,
            POSICAO_Y_FRONT_LEFT
        ),

        new Translation2d(
            POSICAO_X_FRONT_RIGHT,
            POSICAO_Y_FRONT_RIGHT
        ),

        new Translation2d(
            POSICAO_X_BACK_LEFT,
            POSICAO_Y_BACK_LEFT
        ),

        new Translation2d(
            POSICAO_X_BACK_RIGHT,
            POSICAO_Y_BACK_RIGHT
        )
    );
```

**Entendendo o código:**

-   `SwerveDriveKinematics`: classe responsável pelos cálculos de
    movimentação dos módulos.
-   `Translation2d`: representa uma posição em duas dimensões.
-   Os valores representam as posições dos módulos em relação ao centro
    do robô.

Depois de definir as posições, podemos calcular os estados individuais
dos módulos:

``` java
ChassisSpeeds speeds = new ChassisSpeeds(
    velocidadeX,
    velocidadeY,
    velocidadeRotacao
);

SwerveModuleState[] states =
    kinematics.toSwerveModuleStates(speeds);
```

O método `toSwerveModuleStates()` transforma as velocidades do chassi em
estados individuais para cada módulo.

## 9. SwerveModuleState

A classe `SwerveModuleState` representa o estado de movimentação de um
módulo Swerve.

Ela contém principalmente duas informações:

-   Velocidade da roda.
-   Ângulo para o qual a roda deve apontar.

Exemplo:

``` java
SwerveModuleState state = new SwerveModuleState(
    VELOCIDADE_DA_RODA,
    Rotation2d.fromDegrees(ANGULO_DA_RODA)
);
```

Essa classe é importante porque cada módulo pode receber valores
diferentes, permitindo que os quatro trabalhem em conjunto.

## 10. Giroscópio (Gyro)

O giroscópio é um sensor responsável por identificar a orientação e a
rotação do robô.

Ele é especialmente importante para o funcionamento do modo
Field-Centric, pois permite que o sistema saiba para qual direção o robô
está apontado.

Exemplo conceitual utilizando WPILib:

``` java
private final ADXRS450_Gyro gyro = new ADXRS450_Gyro();

Rotation2d heading = gyro.getRotation2d();
```

O método `getRotation2d()` retorna a orientação do giroscópio em formato
compatível com as classes de geometria do WPILib.

Na utilização da YAGSL, o giroscópio normalmente é configurado pelos
arquivos JSON e gerenciado pela própria biblioteca.

## 11. Controle dos módulos utilizando YAGSL

Uma das vantagens da YAGSL é permitir que diversas operações de controle
sejam realizadas por meio de métodos próprios da biblioteca.

Uma chamada de movimentação pode seguir esta ideia:

``` java
swerveDrive.drive(
    translation,
    rotation,
    fieldCentric,
    PARAMETRO_ADICIONAL
);
```

**Entendendo os parâmetros conceitualmente:**

-   `translation`: representa a velocidade de deslocamento desejada.
-   `rotation`: representa a velocidade de rotação.
-   `fieldCentric`: define se o movimento será relativo ao campo.
-   `PARAMETRO_ADICIONAL`: representa outro argumento exigido pela
    assinatura do método.

A assinatura e o significado exato dos parâmetros devem ser conferidos
na versão da YAGSL instalada no projeto.

## 12. Integração com RobotContainer

O `RobotContainer` é responsável por organizar os subsistemas, controles
e comandos do robô.

Para utilizar o `SwerveSubsystem`, precisamos criar uma instância dessa
classe.

Exemplo:

``` java
package frc.robot;

import frc.robot.subsystems.SwerveSubsystem;

public class RobotContainer {

    private final SwerveSubsystem swerve =
        new SwerveSubsystem();

    public RobotContainer() {

        configureBindings();

    }

    private void configureBindings() {

        // Configuração dos controles e comandos.

    }
}
```

Dessa forma, o `RobotContainer` passa a ter acesso ao subsistema
responsável pela movimentação.

Os comandos do controle devem ler os eixos continuamente durante sua
execução, em vez de armazenar os valores apenas na inicialização do
`RobotContainer`.

## 13. Fluxo de funcionamento do Swerve Drive

O funcionamento geral do sistema pode ser compreendido seguindo esta
sequência:

1.  O piloto movimenta o joystick.
2.  O código realiza a leitura dos eixos do controle.
3.  Os valores são interpretados como velocidades nos eixos X, Y e de
    rotação.
4.  O sistema considera a orientação do robô, quando utilizado o modo
    Field-Centric.
5.  A YAGSL e os cálculos de cinemática determinam os movimentos
    necessários para os módulos.
6.  Os motores de tração e direção recebem os comandos correspondentes.
7.  Os encoders e o giroscópio fornecem informações utilizadas pelo
    sistema para acompanhar o comportamento do robô.

## 14. Conclusão

O Swerve Drive é um dos sistemas de movimentação mais versáteis
utilizados na FRC. Seu funcionamento depende da integração entre
motores, encoders, giroscópio, controladores e programação.

A utilização da YAGSL facilita o desenvolvimento desse sistema,
permitindo organizar as configurações por meio de arquivos JSON e
disponibilizar métodos para controlar os módulos.

Compreender a função de cada arquivo e classe é fundamental para
realizar ajustes, identificar problemas e desenvolver melhorias na
movimentação do robô.

Este conhecimento também permite que novos integrantes da PARATECH
compreendam a estrutura do sistema e tenham uma base para continuar o
desenvolvimento da programação.

------------------------------------------------------------------------

**PARATECH FRC #9302 --- FIRST Robotics Competition**

*Documentação técnica do sistema de programação e controle do robô.*
