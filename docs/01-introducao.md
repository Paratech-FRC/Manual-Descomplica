# 01 --- Introdução à FRC

> **Manual Descomplica \| Paratech FRC**\
> Uma introdução ao universo da FIRST Robotics Competition e à
> engenharia por trás dos robôs.

------------------------------------------------------------------------

## 1.1 --- O que é a FIRST?

A **FIRST (For Inspiration and Recognition of Science and Technology)**
é uma organização que promove programas educacionais de ciência,
tecnologia, engenharia e matemática (STEM) por meio de desafios práticos
e atividades colaborativas.

Seu objetivo é aproximar estudantes da engenharia e da tecnologia,
incentivando habilidades como resolução de problemas, criatividade,
comunicação, liderança e trabalho em equipe.

A FIRST oferece diferentes programas para faixas etárias e níveis de
experiência. Um deles é a **FIRST Robotics Competition (FRC)**.

## 1.2 --- O que é a FRC?

A **FIRST Robotics Competition (FRC)** é uma competição internacional de
robótica na qual equipes de estudantes projetam, constroem, programam e
operam robôs para cumprir desafios definidos a cada temporada.

Em geral, cada temporada apresenta um novo jogo, com regras, objetivos,
campo e elementos específicos. As equipes precisam estudar o manual da
competição, desenvolver estratégias e construir um robô capaz de
executar as tarefas propostas.

A FRC reúne diferentes áreas de conhecimento. O resultado depende da
integração entre projeto mecânico, elétrica, programação, estratégia,
operação e organização da equipe.

## 1.3 --- Como funciona uma temporada?

Embora os detalhes mudem de uma temporada para outra, o processo costuma
envolver etapas como:

1.  **Lançamento do jogo:** a FIRST apresenta o desafio e publica as
    regras da temporada.
2.  **Estudo e estratégia:** as equipes analisam o jogo, identificam
    objetivos e definem prioridades.
3.  **Projeto e construção:** são projetados, fabricados e montados os
    mecanismos e sistemas do robô.
4.  **Programação:** a equipe desenvolve o software para controlar os
    mecanismos, sensores e movimentos.
5.  **Testes e ajustes:** o robô é testado para encontrar problemas e
    melhorar seu desempenho.
6.  **Competições:** as equipes participam de eventos, nos quais os
    robôs realizam os desafios em partidas.

Os prazos, formatos e regras específicas devem sempre ser conferidos nos
materiais oficiais da temporada correspondente.

## 1.4 --- Como funciona uma partida?

As partidas de FRC acontecem em um campo de jogo com elementos e
objetivos definidos pelo desafio da temporada.

Normalmente, uma partida possui três períodos:

-   **Autonomous:** período inicial em que o robô executa ações
    programadas sem controle direto dos pilotos.
-   **Teleoperated:** período em que os pilotos controlam o robô por
    meio de controles conectados ao sistema de comunicação.
-   **Endgame:** etapa final, quando podem existir objetivos ou ações
    especiais. As tarefas e regras dependem do jogo da temporada.

A duração de cada período, as pontuações e as ações permitidas variam
conforme o manual oficial de cada ano.

## 1.5 --- As principais áreas de uma equipe FRC

O desenvolvimento de um robô exige a colaboração de diferentes áreas. A
divisão pode variar entre equipes, mas algumas frentes comuns são:

### Engenharia mecânica

Responsável por projetar, fabricar, montar e ajustar a estrutura e os
mecanismos do robô.

Exemplos de atividades: - Projeto de chassis e suportes. -
Desenvolvimento de mecanismos de movimentação. - Seleção de materiais e
componentes. - Ajustes mecânicos e manutenção.

### Engenharia elétrica

Responsável pela instalação e organização dos componentes elétricos e
eletrônicos.

Exemplos de atividades: - Distribuição de energia. - Instalação de
motores e controladores. - Organização da fiação. - Configuração de
sensores e dispositivos de comunicação. - Verificação de conexões e
segurança elétrica.

### Programação

Responsável pelo desenvolvimento do software que permite ao robô
interpretar comandos, controlar mecanismos e utilizar sensores.

Exemplos de atividades: - Programação da movimentação. - Controle de
motores e mecanismos. - Leitura de sensores. - Desenvolvimento de
rotinas autônomas. - Monitoramento, testes e diagnóstico.

### Estratégia e operação

Responsável por estudar o jogo, planejar como a equipe atuará nas
partidas e operar o robô durante as competições.

Exemplos de atividades: - Análise das regras e objetivos. - Planejamento
de estratégias. - Observação do desempenho dos robôs. - Condução e
operação durante as partidas.

Essas áreas trabalham em conjunto. Uma solução de programação, por
exemplo, precisa respeitar os limites mecânicos e elétricos do robô.

## 1.6 --- Como a programação participa do robô?

A programação conecta os comandos dos operadores e as decisões
automáticas aos componentes físicos do robô.

De forma simplificada, o sistema pode:

1.  Receber informações dos controles ou de uma rotina autônoma.
2.  Ler dados de sensores, como encoders e giroscópios.
3.  Processar essas informações.
4.  Calcular as ações necessárias.
5.  Enviar comandos aos controladores de motores e outros dispositivos.

Esse processo acontece continuamente enquanto o robô está habilitado.
Por isso, o software precisa considerar segurança, confiabilidade,
limites dos mecanismos e comportamento esperado dos sensores.

## 1.7 --- O que é o WPILib?

O **WPILib** é um conjunto de bibliotecas, ferramentas e recursos
utilizados para desenvolver software para robôs FRC.

Ele oferece recursos para trabalhar com, por exemplo:

-   Estrutura do programa do robô.
-   Controle de motores e outros dispositivos.
-   Leitura de entradas e sensores.
-   Programação baseada em comandos (*Command-Based*).
-   Comunicação e publicação de dados.
-   Simulação e ferramentas de desenvolvimento.

O WPILib não substitui a necessidade de compreender Java ou C++,
eletrônica e controle. Ele fornece ferramentas para integrar esses
conhecimentos em um projeto de robótica.

A instalação, configuração e estrutura inicial do ambiente serão
abordadas no **Capítulo 02 --- Configuração**.

## 1.8 --- O que você encontrará neste manual?

O Manual Descomplica foi organizado para apresentar os principais
conhecimentos utilizados no desenvolvimento e na compreensão de robôs
FRC.

  Capítulo              Assunto
  --------------------- ----------------------------------------------
  01 --- Introdução     Conhecendo a FRC e o contexto do projeto
  02 --- Configuração   Preparação do ambiente de desenvolvimento
  03 --- Hardware       Componentes físicos, elétricos e eletrônicos
  04 --- Movimentação   Fundamentos de controle e deslocamento
  05 --- Swerve Drive   Funcionamento do sistema Swerve
  06 --- Código         Conceitos de programação e estrutura WPILib
  07 --- Odometry       Estimativa da posição e orientação do robô
  08 --- Limelight      Visão computacional e identificação de alvos
  09 --- Testes         Testes, validação e diagnóstico

Os capítulos podem conter explicações, diagramas, exemplos, templates e
links para materiais oficiais. O formato de cada seção será escolhido de
acordo com o assunto, priorizando a compreensão dos conceitos.

## 1.9 --- Como aproveitar este manual?

Este material foi pensado para pessoas com diferentes níveis de
experiência.

Se você está começando: - Leia os capítulos na ordem sugerida. -
Consulte os termos que ainda não conhece. - Observe os diagramas e
exemplos. - Utilize as referências oficiais para aprofundar o estudo.

Se você já tem experiência: - Utilize o manual como material de
consulta. - Confira as referências e versões das ferramentas. -
Compartilhe conhecimentos que possam complementar a documentação. -
Ajude a revisar e atualizar o conteúdo.

## 1.10 --- Referências oficiais

Para informações atualizadas, consulte prioritariamente as fontes
oficiais:

-   [FIRST --- Site oficial](https://www.firstinspires.org/)
-   [FIRST Robotics
    Competition](https://www.firstinspires.org/programs/frc)
-   [FRC Game & Season
    Info](https://www.firstinspires.org/resource-library/frc)
-   [WPILib Documentation](https://docs.wpilib.org/)
-   [WPILib --- GitHub](https://github.com/wpilibsuite)

As regras da competição, os requisitos técnicos e as versões das
ferramentas podem mudar. Sempre confira a documentação correspondente à
temporada e às versões utilizadas pela equipe.

------------------------------------------------------------------------

## Conclusão

A FRC é muito mais do que construir e programar um robô. É uma
oportunidade de aprender engenharia na prática, trabalhar em equipe,
testar ideias e transformar problemas em soluções.

O **Manual Descomplica** existe para que o conhecimento desenvolvido
pela Paratech FRC não fique limitado a uma única temporada ou geração.

**Uma geração constrói. A próxima aprende, aprimora e evolui.**
