# Processo de trabalho — Caderneta Digital do Coordenador de Turno

## Valores do grupo

| Valor do Manifesto Ágil | Decisão do grupo | O que continua a ter valor (lado direito) |
|---|---|---|
| Indivíduos e interacções mais do que processos e ferramentas | Reunimo-nos (ou falamos) todos os dias de trabalho e resolvemos dúvidas conversando, em vez de esperar por mensagens longas. | Seguimos o processo do Scrum e usamos GitHub Projects para organizar o trabalho. |
| Software funcional mais do que documentação abrangente | No fim de cada sprint, a aplicação tem de correr localmente com a funcionalidade nova. Mostramos um protótipo ao coordenador antes de escrever documentos longos. | Mantemos o README, o processo.md e os ficheiros de sprint actualizados. |
| Colaboração com o cliente mais do que negociação de contratos | O coordenador de turno dá feedback em cada revisão de sprint, e ajustamos o que construímos com base nele. | Os requisitos mínimos do enunciado continuam a ser obrigatórios. |
| Responder a mudanças mais do que seguir um plano | Se o coordenador mudar uma prioridade, o Product Owner reordena o Product Backlog e a mudança entra na sprint seguinte. | Fazemos o planeamento de cada sprint e respeitamos o Objectivo da Sprint. |

**Explicação.** «Mais do que» não significa «em vez de». O Manifesto Ágil valoriza o lado esquerdo, mas o lado direito continua a ter valor. Por exemplo, mostrar um protótipo ao coordenador antes de escrever um documento extenso não quer dizer que deixamos de documentar: documentamos o necessário, depois de ouvir o coordenador e de saber o que realmente faz falta.

## Equipa

| Membro | Responsabilidade (Scrum Guide 2020) | Tarefas concretas no projecto |
|---|---|---|
| António Lucas | Product Owner | Mantém o Product Backlog (histórias de utilizador, prioridades e critérios de aceitação); representa o coordenador de turno; decide a ordem das histórias; aceita ou rejeita o trabalho na revisão da sprint. |
| Marinela Neves | Scrum Master | Garante que o grupo segue o Scrum e o Kanban; organiza os eventos (planeamento, daily, revisão, retrospectiva); mantém o quadro do GitHub Projects e o processo.md; remove obstáculos. |
| António e Marinela | Developers | Planeiam a sprint e criam o Sprint Backlog; programam em Java as histórias escolhidas; fazem commits e pull requests; cumprem a Definição de Pronto; testam a aplicação. |

**Responsabilidades e papéis.** O Scrum Guide 2020 fala em *responsabilidades* (accountabilities) e não em *papéis*. Um papel descreve o cargo de uma pessoa e as tarefas que lhe cabem. Uma responsabilidade significa responder pelo resultado, mesmo que o trabalho seja repartido. Com esta mudança de palavras, as pessoas não ficam limitadas ao que o seu cargo diz: no nosso grupo, de apenas duas pessoas, o António e a Marinela acumulam a responsabilidade de Developers com a de Product Owner e Scrum Master, respectivamente. O António responde pelo valor do produto e pela ordem do backlog, a Marinela responde pela eficácia do processo, e os dois respondem juntos por entregar um incremento utilizável em cada sprint. O Guia também diz que o Scrum Team é uma única equipa, sem hierarquias, e por isso as decisões importantes são conversadas por ambos.

## Eventos

As nossas sprints duram 4 dias reais (2 semanas simuladas). O Scrum Guide 2020 define as durações máximas para uma sprint de um mês. Como a nossa sprint é muito mais curta, os eventos também são mais curtos.

| Evento | Propósito | Quem participa | Duração máxima (Guia, sprint de 1 mês) | Duração escolhida |
|---|---|---|---|---|
| Sprint | Contentor dos outros eventos. É onde as ideias se transformam em valor, num período fixo. | Equipa Scrum (António e Marinela) | 1 mês | 4 dias |
| Planeamento da Sprint (Sprint Planning) | Definir o Objectivo da Sprint e escolher os itens do Product Backlog que entram no Sprint Backlog, com um plano para os fazer. | Equipa Scrum (António, Marinela) | 8 horas | 1h30 (no 1.º dia da sprint) |
| Reunião diária (Daily Scrum) | Verificar o progresso rumo ao Objectivo da Sprint e adaptar o Sprint Backlog para as 24 horas seguintes. | Developers (António e Marinela) | 15 minutos | 15 minutos, por escrito |
| Revisão da Sprint (Sprint Review) | Apresentar o incremento e discutir o que foi feito com o coordenador de turno, para adaptar o Product Backlog. | Equipa Scrum e o coordenador de turno (cliente) | 4 horas | 45 minutos (no último dia) |
| Retrospectiva da Sprint (Sprint Retrospective) | Planear formas de aumentar a qualidade e a eficácia do trabalho do grupo. | Equipa Scrum (António, Marinela) | 3 horas | 30 minutos (no último dia, depois da revisão) |

**Justificação das durações.** O Guia diz que sprints mais curtas têm normalmente eventos mais curtos. A nossa sprint é cerca de 5 vezes mais curta do que uma de um mês, e a equipa é de apenas duas pessoas, com um backlog pequeno. Por isso o planeamento (1h30), a revisão (45 min) e a retrospectiva (30 min) são uma fracção do máximo, mas continuam a cumprir o propósito de cada evento. A reunião diária mantém os 15 minutos, que já são o máximo do Guia.

**Adaptações.**

- **Reunião diária escrita:** como trabalhamos em horários diferentes (manhã, tarde e noite), cada Developer escreve a sua daily num comentário da issue «Daily» no GitHub, até ao fim da sua primeira sessão do dia. Diz o que fez, o que vai fazer e o que o está a bloquear, em relação ao Objectivo da Sprint.
- **Ordem dos eventos:** planeamento no 1.º dia, e revisão seguida da retrospectiva no último dia.
- **Retrospectiva:** revê sempre o «Desafio a vigiar» deste documento.

## Objectivo do Produto e Definição de Pronto

### Objectivo do Produto

Dar ao coordenador de turno uma aplicação web responsiva onde regista e consulta turmas, alunos, ocorrências (com vários alunos), medidas aplicadas e o histórico de cada aluno, em substituição da caderneta em papel, com acesso controlado por perfil.

### Objectivo da Sprint 1

No fim da Sprint 1, um utilizador consegue entrar na Caderneta Digital com a sua palavra-passe e vê apenas as opções que o seu perfil permite.

### Definição de Pronto

Um item só está pronto quando:

1. Cumpre todos os critérios de aceitação da sua história de utilizador.
2. O código compila e a aplicação executa localmente a partir do repositório.
3. Foi testado manualmente com dados fictícios, incluindo pelo menos um caso de erro (por exemplo, palavra-passe errada).
4. Foi revisto pelo outro membro do grupo através de uma pull request.
5. Foi integrado no ramo `develop` sem quebrar o que já funcionava.
6. A issue correspondente foi movida para a coluna «Concluído» do quadro.
7. O README ou o processo.md foram actualizados, se o item mudar a forma de executar ou de trabalhar.

### Explicação: artefactos e compromissos

Segundo o Scrum Guide 2020, cada artefacto tem um compromisso associado, que dá foco e transparência ao trabalho:

| Artefacto | Compromisso | No nosso projecto |
|---|---|---|
| Product Backlog | Objectivo do Produto | A lista de pedidos do coordenador existe para alcançar o objectivo de substituir a caderneta em papel. |
| Sprint Backlog | Objectivo da Sprint | Os itens escolhidos para a Sprint 1 servem o objectivo de entrar com palavra-passe e ver só o que o perfil permite. |
| Incremento | Definição de Pronto | O que entregamos em cada sprint só é incremento se cumprir a lista acima. |

**O que acontece a um item que não cumpre a Definição de Pronto.** Não pode ser integrado como incremento nem apresentado na Revisão da Sprint. Volta ao Product Backlog, onde o Product Owner decide se e quando entra numa sprint futura.

## Regras do quadro

[IMAGEM: inserir aqui a captura de ecrã do quadro, guardada em docs/quadro.png]

### As três práticas do Kanban no nosso quadro

| Prática (The Kanban Guide) | Como aparece no nosso quadro |
|---|---|
| Definir e visualizar o fluxo de trabalho | Cada história é uma issue (cartão) e as colunas mostram as etapas pelas quais passa. A milestone indica a sprint e as etiquetas indicam o tipo de trabalho. |
| Gerir activamente os itens em curso | Limitamos o trabalho em curso, olhamos para os itens parados ou bloqueados na reunião diária e marcamos com a etiqueta «bloqueado» o que não avança. |
| Melhorar o fluxo | Na retrospectiva, olhamos para o quadro (onde os itens ficam parados mais tempo) e decidimos uma melhoria para a sprint seguinte. |

### Fluxo do grupo: o que significa um item estar em cada coluna

| Coluna | Significado |
|---|---|
| Backlog do Produto | A história existe e foi priorizada pelo Product Owner, mas não foi escolhida para a sprint. |
| A fazer (Sprint) | Foi escolhida no planeamento e faz parte do Sprint Backlog, mas ninguém começou. |
| Em curso | Um Developer está a trabalhar nela e já criou o ramo da issue. |
| Em revisão | O código está pronto e há uma pull request aberta, à espera da revisão do outro membro. |
| Concluído | A pull request foi aceite e integrada em `develop`, e a Definição de Pronto está cumprida. |

### Limite de trabalho em curso

O limite da coluna «Em curso» é de **2 itens**. Justificação: somos 2 Developers, por isso cada um trabalha numa história de cada vez. Assim terminamos o que começámos antes de abrir coisas novas, evitamos histórias a meio no fim da sprint e vemos depressa onde está o bloqueio. Um limite maior permitiria muitos itens começados e nenhum acabado, o que é arriscado numa sprint de apenas 4 dias.

## Desafio a vigiar

**Fonte:** Ahmad, M. O.; Markkula, J.; Oivo, M. (2013). *Kanban in software development: A systematic literature review*. 39th Euromicro Conference on Software Engineering and Advanced Applications (SEAA), Santander, 4–6 de Setembro de 2013.

### O que diz o estudo

Os autores fizeram uma revisão sistemática da literatura sobre o uso do Kanban no desenvolvimento de software e analisaram estudos publicados entre 2000 e 2011. Concluem que o uso do Kanban é descrito sobretudo a um nível abstracto, que faltam estudos que expliquem em detalhe como usá-lo, e que são precisos mais estudos empíricos, em particular sobre os desafios relatados.

### Dois benefícios relatados

1. **Melhor comunicação e coordenação** na equipa, graças ao quadro visual, que mostra a todos o estado do trabalho.
2. **Problemas resolvidos mais depressa:** os erros eram corrigidos mais rapidamente, porque o limite de trabalho em curso (WIP) tornava mais fácil lidar com itens bloqueados.

### Dois desafios relatados

1. **Dificuldade em gerir o limite de trabalho em curso.**
2. **Falta de competências específicas e de formação** para usar o Kanban.

### Desafio escolhido: gerir o limite de trabalho em curso

Escolhemos este porque o nosso quadro tem limite de 2 itens em «Em curso», e numa sprint de 4 dias é fácil quebrá-lo: quando um item fica à espera de revisão, a tentação é abrir outro.

**O que vamos fazer para o reduzir:**

- Na reunião diária escrita, cada Developer indica quantos itens tem em «Em curso». O Scrum Master verifica se o limite foi respeitado.
- Se um item está bloqueado ou à espera de revisão, o Developer não abre um terceiro item: ajuda a rever a pull request ou a desbloquear o colega.
- Em cada sprint-N.md registamos quantas vezes o limite foi quebrado e porquê.
- Em todas as retrospectivas revemos este desafio e decidimos se mantemos o limite de 2 ou o ajustamos.

## Como combinamos o Scrum e o Kanban

### Comparação

| Aspecto | Scrum | Kanban |
|---|---|---|
| Ritmo das entregas | Entregas em ciclos fixos, as sprints. Em cada uma, o grupo produz um incremento. | Fluxo contínuo: cada item é entregue quando fica pronto, sem ciclos fixos. |
| Responsabilidades | Três bem definidas: Product Owner, Scrum Master e Developers. | Não define responsabilidades. A equipa decide como se organiza. |
| Mudanças a meio do ciclo | O Objectivo da Sprint não muda durante a sprint. O Sprint Backlog pode ser renegociado se o objectivo não ficar em risco, e novas prioridades esperam pela sprint seguinte. | Aceita mudanças a qualquer momento: quando há capacidade, puxa-se o item mais prioritário. |
| Medidas usadas | Cumprimento do Objectivo da Sprint e incremento que cumpre a Definição de Pronto. | Medidas de fluxo: trabalho em curso (WIP), tempo de ciclo, débito (throughput) e idade dos itens em curso. |

### O que vem do Scrum

- As sprints de 4 dias, com Objectivo da Sprint e eventos (planeamento, daily, revisão, retrospectiva).
- As três responsabilidades (João como Product Owner, Maria como Scrum Master, ambos Developers).
- Os artefactos e os compromissos: Product Backlog, Sprint Backlog, Incremento e Definição de Pronto.

### O que vem do Kanban

- O quadro visual com colunas que representam o fluxo de trabalho.
- O limite de 2 itens em «Em curso».
- As medidas de fluxo e a gestão activa dos itens parados.

### Como as medidas de fluxo apoiam os eventos do Scrum

| Evento | Medida de fluxo usada |
|---|---|
| Planeamento da Sprint | Débito da sprint anterior (quantos itens foram concluídos), para escolher uma quantidade realista de itens. |
| Reunião diária | Itens em «Em curso» (respeita o limite?) e idade dos itens em curso (algum está parado há muito tempo?). |
| Retrospectiva | Tempo de ciclo (dias entre «Em curso» e «Concluído») e o ponto do quadro onde os itens ficaram mais tempo parados. |

## Ferramentas

| Ferramenta | Para que a usamos | Porquê |
|---|---|---|
| Git e Git Bash | Controlo de versões do código. | Exigido pelo enunciado; permite trabalhar em ramos por issue. |
| GitHub (repositório) | Guardar o código, o README, o processo.md e os ficheiros de sprint. | Centraliza o trabalho dos dois membros e o professor tem acesso. |
| GitHub Issues e Milestones | Uma issue por história e uma milestone por sprint. | Liga cada tarefa à sua sprint e ao código. |
| GitHub Projects | O quadro Kanban. | Exigido pelo enunciado; mostra o fluxo e o limite de trabalho em curso. |
| Pull requests | Revisão do código pelo outro membro. | Garante a Definição de Pronto. |
| Java e ficheiros CSV | Implementação e armazenamento de dados. | Decisão do grupo: tecnologia conhecida e sem base de dados. |
| [IDE ou editor que usarem] | Escrever e executar o código. | [justifiquem] |

## Regras de uso da IA

1. A IA é uma ferramenta de apoio. A responsabilidade pelo código e pelo texto entregues é do grupo.
2. Para dúvidas sobre o processo, consultamos primeiro o Scrum Guide 2020, o Kanban Guide e a documentação do GitHub, e só depois a IA.
3. **Texto produzido pela IA:** lemos tudo, comparamos com o Guia (termos, números, durações) e reescrevemos com as nossas palavras. Indicamos a fonte original.
4. **Código produzido pela IA:** só entra no projecto depois de ambos o lermos e percebermos o que faz. Compilamos, executamos e testamos com dados fictícios. A pull request tem de ser revista pelo outro membro, como em qualquer código.
5. Não colocamos dados reais nem palavras-passe verdadeiras em pedidos à IA.
6. Se a IA e o Guia discordarem, vale o Guia.
7. Registamos, em cada sprint-N.md, quando e para que usámos IA.
