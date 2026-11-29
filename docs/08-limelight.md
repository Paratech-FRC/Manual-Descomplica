# 08 — LIMELIGHT
## Sistema de visão computacional e reconhecimento de AprilTags

A Limelight é uma câmera inteligente utilizada na FIRST Robotics Competition (FRC) para identificar objetos, reconhecer AprilTags e fornecer informações visuais ao robô.

Diferentemente de uma câmera convencional, ela possui processamento próprio, permitindo analisar imagens e transmitir informações diretamente para o sistema de controle do robô.

Na PARATECH, utilizamos a Limelight 4 como parte do sistema de visão computacional, principalmente para reconhecimento de AprilTags e auxílio na localização e no alinhamento do robô.

---

## 1. O que é a Limelight?

A Limelight é um dispositivo de visão computacional desenvolvido para aplicações em robótica.

Ela captura imagens do ambiente, processa essas imagens e identifica elementos de interesse, como AprilTags.

As informações obtidas podem ser transmitidas ao roboRIO por meio da NetworkTables, permitindo que o código Java utilize os dados da câmera.

### Principais funcionalidades

| Funcionalidade | Descrição |
|---|---|
| Reconhecimento de AprilTags | Identifica marcadores utilizados na FRC. |
| Detecção de objetos | Identifica elementos configurados na pipeline. |
| Medição de ângulos | Calcula o deslocamento angular do alvo em relação à câmera. |
| Estimativa de posição | Pode fornecer informações sobre a posição do robô no campo. |
| Alinhamento automático | Auxilia o robô a se posicionar em relação a um alvo. |

---

## 2. Como funciona o sistema?

O funcionamento da Limelight pode ser dividido em algumas etapas:

1. A câmera captura imagens do ambiente.
2. O processador interno analisa as imagens.
3. A Limelight identifica os elementos configurados.
4. Os resultados são enviados pela NetworkTables.
5. O código Java recebe e interpreta as informações.
6. O robô utiliza esses dados para executar determinadas ações.

### Fluxo de funcionamento

```text
       AMBIENTE
          |
          v
    LIMELIGHT 4
          |
          v
 PROCESSAMENTO DE IMAGEM
          |
          v
 RECONHECIMENTO DE ALVOS
          |
          v
    NETWORKTABLES
          |
          v
       roboRIO
          |
          v
      CÓDIGO JAVA
          |
          v
  CONTROLE DO ROBÔ
```

### Comunicação entre os componentes

| Componente | Responsabilidade |
|---|---|
| Limelight | Capturar e processar imagens. |
| NetworkTables | Transmitir os dados da câmera. |
| roboRIO | Receber e disponibilizar as informações. |
| Código Java | Interpretar os dados e executar comandos. |

---

## 3. NetworkTables — Comunicação com a Limelight

A NetworkTables é um sistema de comunicação disponibilizado pela WPILib.

Ela permite que diferentes dispositivos compartilhem informações durante o funcionamento do robô.

A Limelight utiliza uma tabela chamada `limelight`, na qual publica informações relacionadas ao reconhecimento de alvos.

### Identificando a tabela

Para acessar os dados da câmera, primeiro precisamos obter a tabela correspondente.

```java
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;

public class LimelightSubsystem {

    private final NetworkTable limelight;

    public LimelightSubsystem() {

        limelight = NetworkTableInstance
            .getDefault()
            .getTable("limelight");

    }
}
```

### Entendendo o código

- `NetworkTableInstance.getDefault()`: acessa a instância principal da NetworkTables.
- `getTable("limelight")`: obtém a tabela utilizada pela câmera.
- `limelight`: armazena a referência para acessar os dados publicados.

**Importante:** o nome da tabela precisa corresponder ao nome configurado na Limelight.

---

## 4. Principais informações transmitidas pela Limelight

A Limelight disponibiliza diferentes valores que podem ser utilizados pelo código do robô.

Entre os principais estão:

| Entrada | Significado |
|---|---|
| `tv` | Indica se um alvo válido foi identificado. |
| `tx` | Deslocamento horizontal do alvo em graus. |
| `ty` | Deslocamento vertical do alvo em graus. |
| `ta` | Área ocupada pelo alvo na imagem, em porcentagem. |
| `tid` | Identificação da AprilTag reconhecida. |
| `botpose_wpiblue` | Estimativa da posição do robô em relação ao campo azul. |
| `botpose_wpired` | Estimativa da posição do robô em relação ao campo vermelho. |

### Entendendo os valores

**tv — Target Valid**

Indica se a câmera encontrou um alvo válido.

- `1`: alvo encontrado.
- `0`: nenhum alvo válido encontrado.

**tx — Horizontal Offset**

Indica quantos graus o alvo está deslocado horizontalmente em relação ao centro da imagem.

- Valor positivo: alvo à direita.
- Valor negativo: alvo à esquerda.
- Valor próximo de zero: alvo próximo ao centro.

**ty — Vertical Offset**

Indica o deslocamento vertical do alvo em relação ao centro da imagem.

**ta — Target Area**

Representa a porcentagem da imagem ocupada pelo alvo identificado.

**tid — Target ID**

Informa o identificador da AprilTag reconhecida.

---

## 5. Lendo os dados da Limelight em Java

Depois de obter a tabela, podemos acessar os valores publicados pela câmera.

### Exemplo em Java

```java
double tv = limelight
    .getEntry("tv")
    .getDouble(0);

double tx = limelight
    .getEntry("tx")
    .getDouble(0);

double ty = limelight
    .getEntry("ty")
    .getDouble(0);

double ta = limelight
    .getEntry("ta")
    .getDouble(0);

double tid = limelight
    .getEntry("tid")
    .getDouble(-1);
```

### Entendendo o código

- `getEntry()`: acessa uma entrada específica da tabela.
- `getDouble()`: obtém o valor numérico publicado.
- O número passado para `getDouble()` representa o valor padrão caso não exista uma informação disponível.

### Verificando se existe um alvo

```java
boolean hasTarget = tv == 1.0;

if (hasTarget) {

    System.out.println("Alvo identificado!");

} else {

    System.out.println("Nenhum alvo encontrado.");

}
```

Essa verificação é importante para evitar que o robô tente utilizar informações de um alvo que não foi identificado.

---

## 6. AprilTags — Reconhecimento de marcadores

As AprilTags são marcadores visuais utilizados na FRC para auxiliar os robôs na localização e no alinhamento.

Cada AprilTag possui um identificador próprio, permitindo que a câmera reconheça qual marcador está observando.

A Limelight consegue identificar esses marcadores e fornecer informações sobre sua posição e orientação.

### Exemplo de funcionamento

```text
       CÂMERA LIMELIGHT
               |
               v
        CAPTURA DA IMAGEM
               |
               v
       IDENTIFICAÇÃO DA TAG
               |
               v
         APRILTAG ID 7
               |
               v
       CÁLCULO DA POSIÇÃO
               |
               v
        DADOS PARA O ROBÔ
```

### Configuração da pipeline

Para trabalhar com AprilTags, precisamos configurar uma pipeline adequada na interface da Limelight.

Configurações importantes:

| Configuração | Valor |
|---|---|
| Pipeline Type | Fiducial Markers |
| Fiducial Family | AprilTag Classic 36h11 |
| Target | AprilTags do campo da FRC |

A configuração deve corresponder ao tipo de marcador utilizado no ambiente.

---

## 7. Controlando o alinhamento com tx

Uma das aplicações mais comuns da Limelight é o alinhamento automático.

Para isso, podemos utilizar o valor `tx`, que representa o deslocamento horizontal do alvo.

O objetivo é fazer com que esse valor se aproxime de zero.

### Exemplo de funcionamento

```text
       ALVO À ESQUERDA
              |
              v
        tx NEGATIVO
              |
              v
       CORRIGIR ROTAÇÃO
              |
              v
       ALVO CENTRALIZADO
              |
              v
           tx = 0
```

### Exemplo em Java

```java
double tx = limelight
    .getEntry("tx")
    .getDouble(0);

double kP = 0.04;

double rotation = -tx * kP;
```

### Entendendo o código

- `tx`: informa o deslocamento horizontal do alvo.
- `kP`: representa o ganho proporcional do controlador.
- `rotation`: representa o valor de correção calculado.

Quanto maior o erro, maior será a correção calculada.

**Atenção:** esse exemplo apresenta apenas o cálculo proporcional. Para controlar o robô de verdade, é necessário aplicar limites de velocidade, verificar a existência de um alvo válido e integrar o resultado ao comando de movimentação do Swerve Drive.

### Exemplo de aplicação com verificação

```java
if (hasTarget) {

    double rotation = -tx * kP;

    // Aplicar limites de velocidade
    rotation = Math.max(-0.5,
        Math.min(0.5, rotation));

    // Utilizar rotation no comando do Swerve

}
```

O limite evita que uma correção muito grande provoque rotações excessivas.

---

## 8. Integrando a Limelight com o Swerve Drive

A Limelight pode trabalhar em conjunto com o sistema Swerve Drive para auxiliar no alinhamento automático do robô.

Enquanto o Swerve Drive controla a movimentação, a Limelight fornece informações sobre a posição do alvo.

Dessa maneira, o código pode calcular correções e orientar o robô até alcançar o alinhamento desejado.

### Funcionamento integrado

```text
       LIMELIGHT
           |
           v
    IDENTIFICA O ALVO
           |
           v
       OBTÉM tx
           |
           v
    CALCULA A CORREÇÃO
           |
           v
      SWERVE DRIVE
           |
           v
     GIRA O ROBÔ
           |
           v
    VERIFICA O ALINHAMENTO
           |
           v
      REPETE O PROCESSO
```

### Exemplo de estrutura

```java
public double getLimelightRotation() {

    double tv = limelight
        .getEntry("tv")
        .getDouble(0);

    double tx = limelight
        .getEntry("tx")
        .getDouble(0);

    if (tv != 1.0) {
        return 0.0;
    }

    double kP = 0.04;

    return -tx * kP;
}
```

Esse método calcula a correção de rotação a partir das informações da câmera.

O resultado pode ser utilizado pelo comando responsável por controlar o Swerve Drive.

**Observação:** a integração final depende da estrutura de comandos e dos métodos de movimentação utilizados na versão YAGSL do projeto.

---

## 9. Limelight e odometria

A Limelight também pode auxiliar o sistema de odometria.

Enquanto a odometria utiliza informações dos encoders e do giroscópio para estimar a posição, a câmera pode fornecer medições visuais baseadas nas AprilTags.

Essas informações podem ser combinadas utilizando o `SwerveDrivePoseEstimator` da WPILib.

### Comparação

| Sistema | Informações utilizadas |
|---|---|
| Odometria | Encoders e giroscópio. |
| Limelight | Imagens e reconhecimento de AprilTags. |
| Pose Estimator | Combinação das informações disponíveis. |

### Dados de posição

A Limelight pode publicar a posição estimada do robô utilizando entradas como:

- `botpose_wpiblue`
- `botpose_wpired`

Essas entradas fornecem arrays com informações de posição e orientação.

### Exemplo de leitura

```java
double[] botpose = limelight
    .getEntry("botpose_wpiblue")
    .getDoubleArray(new double[6]);

double x = botpose[0];
double y = botpose[1];

double yaw = botpose[5];
```

### Entendendo o código

O array contém diferentes informações sobre a posição estimada.

| Índice | Informação |
|---|---|
| `[0]` | X |
| `[1]` | Y |
| `[2]` | Z |
| `[3]` | Roll |
| `[4]` | Pitch |
| `[5]` | Yaw |

**Importante:** antes de utilizar esses dados, é necessário verificar se a medição é válida, se existe uma AprilTag reconhecida e se a configuração da câmera está correta.

### Utilizando as informações na WPILib

Quando existe um `SwerveDrivePoseEstimator` disponível, podemos adicionar uma medição visual utilizando:

```java
poseEstimator.addVisionMeasurement(
    visionPose,
    timestamp
);
```

- `visionPose`: posição estimada pela câmera, convertida para `Pose2d`.
- `timestamp`: instante em que a medição foi realizada.

A medição precisa utilizar o mesmo sistema de coordenadas do estimador e um timestamp adequado, considerando a latência da câmera.

Esse exemplo demonstra a API da WPILib. A integração com o YAGSL depende de como o estimador está configurado no projeto.

---

## 10. Publicando informações no SmartDashboard

Podemos utilizar o SmartDashboard para acompanhar os valores recebidos pela Limelight.

Isso facilita os testes e a identificação de problemas durante o desenvolvimento.

### Exemplo em Java

```java
SmartDashboard.putNumber(
    "Limelight/tx",
    tx
);

SmartDashboard.putNumber(
    "Limelight/ty",
    ty
);

SmartDashboard.putNumber(
    "Limelight/ta",
    ta
);

SmartDashboard.putNumber(
    "Limelight/AprilTag ID",
    tid
);

SmartDashboard.putBoolean(
    "Limelight/Target Found",
    hasTarget
);
```

### Exemplo de visualização

| Informação | Exemplo ilustrativo |
|---|---:|
| tx | -2.5° |
| ty | 1.8° |
| ta | 4.2% |
| AprilTag ID | 7 |
| Target Found | true |

Esses valores são fictícios e servem apenas para demonstrar como as informações podem ser acompanhadas.

---

## 11. Testes e diagnósticos

Para verificar se a Limelight está funcionando corretamente, é importante realizar alguns testes.

### Procedimento recomendado

1. Verificar se a câmera está ligada.
2. Conferir a conexão de rede.
3. Acessar a interface da Limelight.
4. Verificar se a imagem está sendo recebida.
5. Configurar a pipeline de AprilTags.
6. Apontar a câmera para uma AprilTag conhecida.
7. Conferir se o identificador está sendo reconhecido.
8. Verificar os valores `tv`, `tx`, `ty` e `tid`.
9. Conferir se as informações chegam ao roboRIO pela NetworkTables.
10. Testar o alinhamento automático em uma área segura.

### Problemas comuns

| Problema | Possível causa |
|---|---|
| Câmera sem imagem | Problema de alimentação ou conexão. |
| Nenhuma AprilTag identificada | Pipeline incorreta ou iluminação inadequada. |
| `tv` permanece em zero | Nenhum alvo válido foi reconhecido. |
| `tx` não muda | Problema na leitura ou ausência de alvo. |
| Dados não chegam ao roboRIO | Problema de comunicação pela NetworkTables. |
| Posição incorreta | Configuração de câmera, calibração ou coordenadas. |

---

## 12. Importância da Limelight na FRC

A visão computacional permite desenvolver funcionalidades mais avançadas para o robô.

Com a Limelight, podemos implementar:

- Reconhecimento de AprilTags.
- Alinhamento automático.
- Auxílio na localização do robô.
- Correção da estimativa de posição.
- Detecção de elementos do campo.
- Integração com rotinas autônomas.

Esses recursos ajudam a melhorar a precisão e a eficiência do robô durante as partidas.

---

## 13. Conclusão

A Limelight é um componente importante para o desenvolvimento de sistemas de visão computacional na FRC.

Por meio do processamento de imagens, reconhecimento de AprilTags e comunicação pela NetworkTables, ela fornece informações que podem ser utilizadas pelo código Java para auxiliar na movimentação e localização do robô.

Sua integração com o Swerve Drive e com os sistemas de odometria permite desenvolver funcionalidades mais avançadas, contribuindo para um robô mais preciso e inteligente.

---

## Referências

- [Limelight Documentation](https://docs.limelightvision.io/)
- [WPILib Documentation](https://docs.wpilib.org/)
- [WPILib API Documentation](https://github.wpilib.org/allwpilib/docs/release/java/)
- [YAGSL Documentation](https://docs.yagsl.com/)

---

**PARATECH FRC — Equipe 9302**

*Documentação técnica do sistema de programação e controle do robô.*
