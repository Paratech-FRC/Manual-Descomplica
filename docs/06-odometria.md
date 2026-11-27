
# 6. Odometria

## 1. O que é odometria?

A odometria é o sistema utilizado pelo robô para estimar sua posição e orientação dentro do campo durante uma partida.

Em um robô com Swerve Drive, ela permite acompanhar três informações principais:

- **X:** posição horizontal do robô no campo.
- **Y:** posição vertical do robô no campo.
- **Theta (θ):** orientação angular do robô, indicando para qual direção ele está apontando.

Essas informações permitem que o robô tenha uma estimativa de onde está e como está se movimentando.

## 2. Como funciona a odometria?

A odometria utiliza informações coletadas pelos sensores instalados no robô para calcular sua posição.

Em um Swerve Drive, os principais componentes utilizados são:

### Encoders

Os encoders são sensores responsáveis por medir o movimento dos motores ou das rodas.

No Swerve Drive, eles ajudam a identificar quanto cada roda se deslocou e qual é o estado de cada módulo.

### Giroscópio (Gyroscope)

O giroscópio mede a orientação e a rotação do robô.

Um exemplo de sensor utilizado na FRC é o Pigeon, da CTRE. Ele fornece informações sobre os ângulos do robô, ajudando o sistema a identificar para qual direção o chassi está apontando.

### Módulos Swerve

Cada módulo possui informações sobre a velocidade da roda e seu ângulo de direção.

O sistema utiliza os dados dos quatro módulos para calcular como o robô está se movimentando.

## 3. O que é Pose2d?

Na WPILib, a classe `Pose2d` representa a posição de um objeto em um espaço bidimensional.

Ela reúne três informações:

- Coordenada X.
- Coordenada Y.
- Rotação do robô.

Exemplo:

```java
Pose2d pose = new Pose2d(
    2.0,
    3.0,
    Rotation2d.fromDegrees(90)
);
```

Nesse exemplo, estamos representando uma posição com coordenadas X e Y e uma orientação de 90 graus.

É importante entender que esse exemplo apenas cria uma representação de posição. Ele não movimenta o robô nem calcula sua odometria.

## 4. O que é SwerveDriveOdometry?

A classe `SwerveDriveOdometry`, disponibilizada pela WPILib, é utilizada para calcular a posição estimada de um robô com Swerve Drive.

Ela recebe informações como:

- Ângulo fornecido pelo giroscópio.
- Estado dos módulos Swerve.
- Posição anterior estimada.

Com essas informações, o sistema atualiza a posição do robô conforme ele se movimenta.

De maneira simplificada, o funcionamento pode ser representado assim:

```text
Encoders dos módulos
          +
     Giroscópio
          |
          v
      Odometria
          |
          v
    Posição estimada
       X, Y e θ
```

Em projetos que utilizam YAGSL, boa parte da integração com os módulos e a odometria já é realizada pela própria biblioteca.

Por isso, é importante verificar quais recursos já são disponibilizados pela versão utilizada no projeto antes de implementar outro sistema de odometria.

## 5. O que é SwerveDrivePoseEstimator?

Além da odometria tradicional, a WPILib disponibiliza a classe `SwerveDrivePoseEstimator`.

Ela funciona de maneira semelhante à odometria, mas também permite combinar informações de outras fontes de localização, como câmeras de visão computacional.

Por exemplo, uma câmera equipada com um sistema de reconhecimento de AprilTags pode fornecer uma estimativa da posição do robô no campo.

O Pose Estimator consegue combinar essas informações com os dados dos encoders e do giroscópio para melhorar a estimativa da posição.

A diferença principal é:

| Sistema | Funcionamento |
|---|---|
| `SwerveDriveOdometry` | Calcula a posição utilizando os sensores de movimento do robô. |
| `SwerveDrivePoseEstimator` | Combina os dados de movimento com outras medições de localização, como visão computacional. |

O uso de um Pose Estimator não garante uma posição perfeita. A qualidade da estimativa depende da precisão dos sensores e das configurações utilizadas.

## 6. Obtendo a posição do robô com YAGSL

A biblioteca YAGSL oferece recursos para controlar o Swerve Drive e acompanhar a posição estimada do robô.

Em uma implementação que disponibilize o objeto `SwerveDrive` por meio da variável `swerveDrive`, podemos obter a posição estimada utilizando:

```java
Pose2d robotPose = swerveDrive.getPose();
```

Essa variável representa a posição estimada atual do robô.

Também é possível acessar individualmente as coordenadas:

```java
double x = robotPose.getX();
double y = robotPose.getY();

double angle = robotPose.getRotation().getDegrees();
```

Assim, podemos obter:

- `x`: posição horizontal.
- `y`: posição vertical.
- `angle`: orientação em graus.

**Observação:** os nomes e as assinaturas dos métodos devem ser conferidos na versão do YAGSL utilizada pelo projeto. O exemplo demonstra o conceito de acesso à posição estimada.

## 7. Reiniciando a posição do robô

Em determinadas situações, pode ser necessário definir novamente a posição inicial do robô.

Isso pode acontecer, por exemplo, no início de uma partida ou durante testes.

Na WPILib, a classe `Pose2d` pode ser utilizada para representar a posição inicial desejada.

Exemplo conceitual:

```java
Pose2d initialPose = new Pose2d(
    1.0,
    1.0,
    Rotation2d.fromDegrees(0)
);
```

Essa variável representa uma posição inicial no campo.

Em projetos com YAGSL, a redefinição da posição deve ser feita utilizando o método disponibilizado pela versão instalada da biblioteca.

É importante lembrar que a posição estimada precisa estar coerente com a posição real do robô no campo. Caso contrário, os cálculos posteriores poderão apresentar erros.

## 8. Odometria e NetworkTables

A NetworkTables é um sistema de comunicação utilizado na FRC para compartilhar informações entre o código do robô e outros programas.

Com ela, podemos enviar os valores da odometria para ferramentas externas, como o AdvantageScope.

Por exemplo, podemos publicar as coordenadas do robô:

```java
double x = robotPose.getX();
double y = robotPose.getY();

SmartDashboard.putNumber("Odometria/X", x);
SmartDashboard.putNumber("Odometria/Y", y);

SmartDashboard.putNumber(
    "Odometria/Theta",
    robotPose.getRotation().getDegrees()
);
```

Nesse exemplo:

- `Odometria/X` recebe a coordenada X.
- `Odometria/Y` recebe a coordenada Y.
- `Odometria/Theta` recebe a orientação angular.

O `SmartDashboard` utiliza a infraestrutura de NetworkTables para publicar esses valores.

Dessa maneira, outros programas conectados ao robô podem acompanhar as informações.

## 9. Visualizando a odometria no AdvantageScope

O AdvantageScope é uma ferramenta utilizada para visualizar dados enviados pelo robô durante os testes e as partidas.

Ele permite acompanhar informações como:

- Posição estimada do robô.
- Orientação do chassi.
- Velocidade de deslocamento.
- Dados dos módulos Swerve.
- Valores publicados na NetworkTables.

Quando os dados de posição estão sendo publicados corretamente, é possível utilizar os recursos de visualização do AdvantageScope para acompanhar o deslocamento do robô.

Isso facilita a identificação de problemas, como:

- Posição estimada diferente da posição real.
- Giroscópio com orientação incorreta.
- Encoders apresentando valores inconsistentes.
- Deslocamento estimado em uma direção diferente da esperada.

## 10. Como testar a odometria?

Antes de utilizar a odometria em funcionalidades mais avançadas, é importante verificar se ela está funcionando corretamente.

Uma sequência de testes pode ser realizada da seguinte maneira:

1. Ligue o robô e verifique se o giroscópio está funcionando.
2. Coloque o robô em uma posição conhecida do campo.
3. Verifique se os módulos Swerve estão fornecendo informações corretamente.
4. Movimente o robô para frente e observe as coordenadas.
5. Movimente o robô lateralmente e verifique a atualização da posição.
6. Gire o robô e observe a alteração do ângulo.
7. Compare os valores apresentados no AdvantageScope com os movimentos realizados.

Se os valores não corresponderem aos movimentos, será necessário verificar os sensores, as configurações dos módulos e a integração da odometria.

## 11. Importância da odometria na FRC

A odometria é um dos recursos fundamentais para o desenvolvimento de robôs autônomos na FIRST Robotics Competition.

Ela permite que o robô tenha uma estimativa de sua posição no campo, possibilitando o desenvolvimento de funcionalidades mais avançadas, como:

- Deslocamento automático até posições específicas.
- Seguir trajetórias previamente definidas.
- Alinhamento automático com objetivos.
- Integração com sistemas de visão computacional.
- Navegação autônoma durante a partida.

Além disso, a odometria facilita os testes e diagnósticos, pois permite acompanhar como o robô interpreta seus próprios movimentos.

## 12. Conclusão

A odometria é responsável por estimar a posição e a orientação do robô durante seu funcionamento. Para isso, utiliza informações dos encoders, do giroscópio e dos módulos Swerve.

Com o auxílio da WPILib e da YAGSL, é possível integrar esses dados e acompanhar a posição estimada do robô.

Esse sistema é essencial para o desenvolvimento de funcionalidades autônomas, permitindo que o robô não apenas execute movimentos, mas também tenha uma estimativa de onde está localizado no campo.
