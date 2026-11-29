# 08 — TESTES E DIAGNÓSTICOS
## Verificação, identificação e correção de problemas no robô

Durante o desenvolvimento de um robô para a FIRST Robotics Competition (FRC), é essencial realizar testes frequentes para verificar se os componentes, sensores e sistemas de programação estão funcionando corretamente.

Os testes permitem identificar falhas antes das competições, enquanto os diagnósticos ajudam a compreender suas possíveis causas e encontrar soluções.

Neste tópico, apresentamos procedimentos e ferramentas que podem ser utilizados pela equipe PARATECH para verificar o funcionamento do robô.

---

## 1. Por que realizar testes?

Um robô é formado por diferentes sistemas que precisam trabalhar em conjunto. Um problema em apenas um componente pode afetar o funcionamento de todo o conjunto.

Por isso, os testes devem acontecer durante todas as etapas do desenvolvimento, e não somente antes das competições.

### Principais objetivos

- Verificar se os motores respondem aos comandos.
- Conferir a comunicação entre o Driver Station e o roboRIO.
- Identificar problemas nas conexões CAN.
- Validar a leitura dos sensores.
- Conferir o funcionamento do Swerve Drive.
- Verificar a comunicação com a Limelight.
- Avaliar o comportamento do robô durante o Autonomous.
- Identificar erros no código e na configuração dos dispositivos.

---

## 2. Verificações antes de ligar o robô

Antes de energizar o robô, é importante realizar uma inspeção física.

Essa etapa ajuda a evitar danos aos componentes e acidentes durante os testes.

### Checklist de inspeção

| Item | O que verificar |
|---|---|
| Bateria | Fixação, carga e conexões. |
| RoboRIO | Alimentação e conexões. |
| Fiação | Cabos soltos, danificados ou mal conectados. |
| CAN | Conexões e continuidade da rede. |
| Motores | Fixação e conexões elétricas. |
| Controladores | Alimentação e comunicação. |
| Sensores | Fixação e cabeamento. |
| Rodas | Fixação e ausência de obstáculos. |

### Procedimento recomendado

1. Desligar o robô antes de mexer nas conexões.
2. Conferir se os cabos estão bem encaixados.
3. Verificar se não existem fios desencapados ou danificados.
4. Conferir a fixação dos motores e mecanismos.
5. Retirar ferramentas e objetos soltos da área de movimentação.
6. Garantir que todos estejam afastados das partes móveis.
7. Ligar o robô somente após a inspeção.

**Segurança:** nunca coloque as mãos próximas às rodas, engrenagens ou mecanismos enquanto o robô estiver habilitado. Sempre que possível, mantenha as rodas suspensas durante os primeiros testes de movimentação.

---

## 3. Driver Station — Verificando a comunicação

O Driver Station é o programa utilizado para conectar o computador ao robô, acompanhar seu estado e habilitar os modos de operação.

Por meio dele, podemos verificar se o roboRIO está conectado e se o robô está recebendo as informações necessárias.

### Principais indicadores

| Indicador | Significado |
|---|---|
| Robot Code | Indica se o código do robô está em execução. |
| Communications | Indica o estado da comunicação com o roboRIO. |
| Robot Enabled | Indica se o robô está habilitado. |
| DS Attached | Indica se o Driver Station está conectado. |
| Battery Voltage | Apresenta a tensão da bateria. |

### Verificações recomendadas

1. Abrir o Driver Station.
2. Conectar o computador à rede do robô.
3. Conferir se o roboRIO aparece conectado.
4. Verificar se o indicador de comunicação está normal.
5. Conferir se o código do robô está em execução.
6. Observar a tensão da bateria.
7. Verificar se o joystick ou controle está sendo reconhecido.

### Quando a comunicação apresenta problemas

Se o Driver Station não conseguir se comunicar com o roboRIO, verifique:

- Se o rádio do robô está ligado.
- Se o computador está conectado à rede correta.
- Se os cabos Ethernet estão conectados corretamente.
- Se o roboRIO está recebendo alimentação.
- Se o endereço de rede e a configuração do projeto estão corretos.

**Importante:** o indicador de comunicação e o indicador de execução do código representam situações diferentes. O robô pode estar conectado ao Driver Station, mas apresentar problemas na execução do Robot Code.

---

## 4. Verificando a rede CAN

A rede CAN é utilizada para permitir a comunicação entre o roboRIO e diversos dispositivos do robô, como controladores de motores e sensores compatíveis.

Uma conexão CAN incorreta pode impedir que determinados dispositivos sejam reconhecidos ou controlados.

### Estrutura simplificada

```text
              roboRIO
                 |
                 v
             REDE CAN
                 |
       +---------+---------+
       |         |         |
       v         v         v
    SPARK MAX  SPARK MAX  SENSOR
       |         |
       v         v
     MOTOR     MOTOR
```

### O que verificar?

- Se os cabos CAN High e CAN Low estão conectados corretamente.
- Se não existem conexões soltas.
- Se os dispositivos possuem identificadores CAN diferentes.
- Se a rede está devidamente terminada.
- Se os controladores aparecem nas ferramentas de diagnóstico.

### Problemas comuns

| Problema | Possível causa |
|---|---|
| Motor não responde | Controlador sem comunicação ou alimentação. |
| Dispositivo não aparece | ID incorreto ou conexão CAN interrompida. |
| Comunicação instável | Cabo danificado ou conexão inadequada. |
| Vários dispositivos falham | Problema em um trecho da rede ou na alimentação. |

**Atenção:** desligue o robô antes de alterar a fiação CAN. Não conecte ou desconecte cabos com o sistema energizado.

---

## 5. Testando os motores e controladores

Os motores são responsáveis pela movimentação do robô e pelo funcionamento dos mecanismos.

Cada motor precisa ser testado individualmente antes de realizar testes com o sistema completo.

### Exemplo de comando de motor em Java

O exemplo abaixo demonstra a utilização de um controlador de motor compatível com a biblioteca REVLib.

```java
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel;

public class MotorTeste {

    private final SparkMax motor;

    public MotorTeste() {

        motor = new SparkMax(
            1,
            SparkLowLevel.MotorType.kBrushless
        );

    }

    public void testarMotor(double velocidade) {

        motor.set(velocidade);

    }

    public void pararMotor() {

        motor.stopMotor();

    }
}
```

### Entendendo o código

- `SparkMax`: representa o controlador do motor.
- `1`: exemplo de identificador CAN.
- `kBrushless`: indica a utilização de um motor sem escovas.
- `set()`: define a saída do motor.
- `stopMotor()`: interrompe o comando do motor.

**Observação:** o ID apresentado é apenas ilustrativo. A biblioteca e as assinaturas devem corresponder à versão REVLib instalada no projeto.

### Cuidados durante o teste

1. Testar um motor por vez.
2. Começar com uma velocidade baixa.
3. Observar o sentido de rotação.
4. Verificar ruídos ou vibrações incomuns.
5. Conferir se o controlador apresenta falhas.
6. Interromper o teste se houver comportamento inesperado.

---

## 6. Testando o Swerve Drive

O Swerve Drive possui quatro módulos independentes. Cada módulo precisa controlar a velocidade e o ângulo da própria roda.

Por isso, é importante verificar cada módulo antes de testar a movimentação completa do robô.

### Componentes de cada módulo

| Componente | Função |
|---|---|
| Motor de direção (Steer) | Altera o ângulo da roda. |
| Motor de movimentação (Drive) | Controla a velocidade da roda. |
| Encoder de direção | Informa o ângulo do módulo. |
| Encoder de movimentação | Informa o deslocamento da roda. |

### Testes recomendados

- Verificar se os quatro módulos respondem.
- Conferir se os ângulos correspondem aos comandos.
- Verificar se as rodas giram no sentido esperado.
- Conferir se os encoders apresentam leituras coerentes.
- Testar a movimentação para frente e para trás.
- Testar a movimentação lateral.
- Testar a rotação do chassi.
- Verificar se o controle Field-Centric funciona corretamente.

### Testando a leitura da posição

Se o projeto utiliza YAGSL, podemos acompanhar a posição estimada do robô por meio do objeto de movimentação.

```java
Pose2d robotPose = swerveDrive.getPose();

double x = robotPose.getX();
double y = robotPose.getY();

double angle = robotPose
    .getRotation()
    .getDegrees();
```

Esses valores podem ajudar a identificar se a odometria está atualizando corretamente durante os testes.

**Importante:** esse exemplo depende da estrutura e da versão da API YAGSL utilizada no projeto.

---

## 7. Testando os sensores

Os sensores fornecem informações importantes para o funcionamento dos sistemas do robô.

Um sensor com leitura incorreta pode causar erros na movimentação, no alinhamento e na localização.

### Sensores que podem ser verificados

| Sensor | O que verificar |
|---|---|
| Encoder | Se os valores mudam conforme o movimento. |
| Giroscópio | Se a orientação acompanha a rotação do robô. |
| Sensor de distância | Se identifica corretamente os objetos. |
| Limelight | Se reconhece os alvos configurados. |
| Sensores dos módulos | Se apresentam leituras coerentes. |

### Exemplo: verificando o giroscópio

Considerando que o projeto utilize um objeto de giroscópio compatível com a API do sensor:

```java
double heading = gyro.getYaw().getValueAsDouble();

SmartDashboard.putNumber(
    "Sensores/Gyro",
    heading
);
```

O valor pode ser acompanhado no SmartDashboard para verificar se muda quando o robô gira.

**Observação:** o método de leitura depende do modelo do giroscópio e da biblioteca utilizada. O exemplo deve ser adaptado ao sensor instalado.

---

## 8. Testando a Limelight

A Limelight precisa ser verificada tanto individualmente quanto em conjunto com o código do robô.

O primeiro passo é confirmar se a câmera está capturando imagens e reconhecendo os alvos.

### Informações importantes

| Entrada | O que verificar |
|---|---|
| `tv` | Se um alvo válido foi identificado. |
| `tx` | Se o deslocamento horizontal muda. |
| `ty` | Se o deslocamento vertical muda. |
| `tid` | Se o identificador da AprilTag está correto. |

### Exemplo em Java

```java
double tv = limelight
    .getEntry("tv")
    .getDouble(0);

double tx = limelight
    .getEntry("tx")
    .getDouble(0);

double tid = limelight
    .getEntry("tid")
    .getDouble(-1);

SmartDashboard.putBoolean(
    "Limelight/Target Found",
    tv == 1.0
);

SmartDashboard.putNumber(
    "Limelight/Horizontal Offset",
    tx
);

SmartDashboard.putNumber(
    "Limelight/AprilTag ID",
    tid
);
```

### Procedimento de teste

1. Acessar a interface da Limelight.
2. Conferir se a imagem está sendo transmitida.
3. Selecionar a pipeline de AprilTags.
4. Apontar a câmera para uma AprilTag.
5. Verificar se o identificador aparece corretamente.
6. Observar se `tx` muda ao movimentar a câmera.
7. Conferir se os dados chegam ao roboRIO.

---

## 9. SmartDashboard e AdvantageScope

O SmartDashboard e o AdvantageScope permitem acompanhar informações publicadas pelo código do robô.

Essas ferramentas são úteis para observar valores dos sensores, estados dos mecanismos e dados de movimentação.

### Publicando informações

Podemos utilizar o SmartDashboard para enviar valores à NetworkTables.

```java
SmartDashboard.putNumber(
    "Diagnostico/Velocidade",
    velocidade
);

SmartDashboard.putNumber(
    "Diagnostico/Angulo",
    angulo
);

SmartDashboard.putBoolean(
    "Diagnostico/Alvo Encontrado",
    hasTarget
);
```

### O que pode ser acompanhado?

- Tensão da bateria.
- Velocidade dos motores.
- Ângulos dos módulos.
- Orientação do giroscópio.
- Coordenadas da odometria.
- Informações da Limelight.
- Estados dos mecanismos.

### Utilizando o AdvantageScope

O AdvantageScope permite visualizar e analisar dados transmitidos pelo robô.

Ele pode ser utilizado para:

- Acompanhar gráficos de sensores.
- Observar a movimentação do robô.
- Analisar a odometria.
- Comparar valores durante diferentes testes.
- Identificar alterações inesperadas nos dados.

---

## 10. Testes em simulação

A simulação permite testar partes do código sem precisar movimentar o robô físico.

Ela é útil para verificar a lógica dos comandos, o comportamento de mecanismos simulados e a integração de determinadas funcionalidades.

### Vantagens da simulação

- Testar comandos sem movimentar o robô real.
- Identificar erros de lógica.
- Verificar sequências autônomas.
- Observar valores simulados.
- Desenvolver funcionalidades antes dos testes físicos.

### Diferença entre simulação e robô real

| Simulação | Robô real |
|---|---|
| Utiliza modelos simulados. | Utiliza componentes físicos. |
| Não reproduz perfeitamente todos os comportamentos. | Está sujeito a condições mecânicas e elétricas reais. |
| Ajuda a validar a lógica. | Permite validar o funcionamento completo. |

**Importante:** um código funcionar na simulação não garante que funcionará no robô físico. Alimentação, conexões, IDs CAN, calibração e configurações precisam ser verificados separadamente.

---

## 11. Identificando erros no código

Além dos problemas físicos, erros de programação também podem impedir o funcionamento correto do robô.

Durante o desenvolvimento, é importante observar as mensagens apresentadas pelo console e pelo processo de compilação.

### Tipos de problemas

| Tipo | Exemplo |
|---|---|
| Erro de compilação | Importação incorreta ou método inexistente. |
| Erro de configuração | ID CAN ou caminho de arquivo incorreto. |
| Erro de lógica | Condição que impede um comando de executar. |
| Erro de comunicação | Dados que não chegam pela NetworkTables. |
| Erro de execução | Exceção durante o funcionamento do programa. |

### Comandos úteis do Gradle

Para compilar o projeto:

```bat
gradlew.bat build
```

Para compilar e verificar o resultado com mais detalhes:

```bat
gradlew.bat build --stacktrace
```

Para enviar o código ao roboRIO:

```bat
gradlew.bat deploy
```

O comando de deploy deve ser executado somente depois de verificar se o projeto compila e se o robô está conectado corretamente.

---

## 12. Método organizado de diagnóstico

Quando um problema aparece, é importante evitar alterações aleatórias no código.

O ideal é seguir uma sequência de verificações para descobrir em qual parte do sistema está a falha.

### Fluxo de diagnóstico

```text
       PROBLEMA IDENTIFICADO
                |
                v
      VERIFICAR A ALIMENTAÇÃO
                |
                v
       VERIFICAR AS CONEXÕES
                |
                v
      VERIFICAR A COMUNICAÇÃO
                |
                v
       VERIFICAR OS SENSORES
                |
                v
        ANALISAR O CÓDIGO
                |
                v
       REALIZAR NOVO TESTE
                |
                v
       PROBLEMA RESOLVIDO?
             /      \
           SIM      NÃO
            |        |
            v        v
         REGISTRAR  CONTINUAR
          O TESTE   INVESTIGANDO
```

### Boas práticas

1. Identificar exatamente o comportamento incorreto.
2. Registrar quando o problema acontece.
3. Verificar primeiro a parte física.
4. Conferir a comunicação dos dispositivos.
5. Observar os valores dos sensores.
6. Analisar as mensagens de erro.
7. Alterar uma coisa por vez.
8. Repetir o teste para confirmar a solução.

---

## 13. Registro dos testes

Registrar os resultados é importante para acompanhar a evolução do robô e evitar que problemas já resolvidos apareçam novamente.

### Modelo de registro

| Informação | Descrição |
|---|---|
| Data | Dia em que o teste foi realizado. |
| Sistema | Parte do robô que foi testada. |
| Procedimento | O que foi realizado. |
| Resultado | Comportamento observado. |
| Problema | Falha identificada, se houver. |
| Solução | Alteração realizada para corrigir a falha. |

### Exemplo

| Informação | Registro ilustrativo |
|---|---|
| Sistema | Swerve Drive |
| Procedimento | Teste de movimentação lateral. |
| Resultado | Robô movimentou-se na direção esperada. |
| Problema | Nenhum identificado. |
| Solução | Não foi necessária. |

Manter esse tipo de registro facilita o trabalho em equipe e ajuda novos integrantes a compreenderem o histórico de desenvolvimento do robô.

---

## 14. Conclusão

Os testes e diagnósticos são fundamentais para garantir o funcionamento correto e seguro de um robô da FRC.

Por meio da inspeção física, da verificação da comunicação, da análise dos sensores e da utilização de ferramentas como Driver Station, SmartDashboard e AdvantageScope, é possível identificar problemas e desenvolver soluções de maneira organizada.

A realização frequente desses procedimentos contribui para um robô mais confiável, facilita a manutenção e prepara a equipe para as situações encontradas durante as competições.

---

## Referências

- [WPILib Documentation](https://docs.wpilib.org/)
- [WPILib API Documentation](https://github.wpilib.org/allwpilib/docs/release/java/)
- [REV Robotics Documentation](https://docs.revrobotics.com/)
- [YAGSL Documentation](https://docs.yagsl.com/)
- [Limelight Documentation](https://docs.limelightvision.io/)
- [AdvantageScope Documentation](https://docs.advantagescope.org/)

---

**PARATECH FRC — Equipe 9302**

*Documentação técnica do sistema de programação e controle do robô.*
