# Sprint 1 — Base da aplicação e acesso seguro

| | |
| --- | --- |
| **Sprint** | 1 de 5 |
| **Semanas simuladas** | 1 e 2 |
| **Datas** | 24 a 27 de novembro de 2026 (4 dias reais) |
| **Responsável pelo registo** | Membro 1 (Product Owner) |
| **Etiqueta Git** | `sprint-1` (criada no último commit da `main`, `f542ad4`) |

## Objetivo da Sprint

No fim da Sprint 1, o coordenador de turno consegue iniciar sessão na aplicação com o seu perfil e consultar o painel com dados fictícios, estando concluídos o repositório e o quadro, o documento de requisitos e o diagrama de casos de uso, o modelo de dados, a autenticação com controlo de acesso por perfil e a base da interface responsiva e acessível.

## Planeamento da Sprint (Dia 1 — 24/11/2026)

Itens escolhidos para o Sprint Backlog. Cada item corresponde a uma issue no GitHub; o número da issue é acrescentado à tabela quando for criada.

| # | Item | Responsável | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| — | Configurar o repositório, o quadro GitHub Projects (colunas, campo de iteração com as cinco sprints, vistas «Lista do produto» e «Sprint actual») e as etiquetas | Membro 2 | Quadro público com as colunas do fluxo; campo de iteração com as datas das sprints; duas vistas criadas; etiquetas `sprint-N` e `bloqueado` |
| — | Documento de requisitos: atores, perfis de utilizador, requisitos funcionais e não funcionais (incluindo usabilidade, acessibilidade e segurança) | Membro 1 | Atores e perfis definidos; requisitos funcionais e não funcionais classificados; produto mínimo obrigatório identificado |
| — | Diagrama de casos de uso (obrigatório) | Membro 4 | Casos de uso dos cinco módulos do produto mínimo com atores e relações; revisto pelo Membro 1 |
| — | Modelo de dados: utilizadores, turmas, alunos, encarregados de educação, ocorrências e medidas, com relações | Membro 4 | Entidades, atributos e relações descritos; cobre os cinco módulos; revisto pelo Membro 2 |
| #1, #2 | Autenticação por e-mail e palavra-passe e controlo de acesso por perfil (Coordenador de Turno, Professor, Direção) | Membro 1 | Só utilizadores com credenciais válidas iniciam sessão; cada perfil só vê e faz o que lhe é permitido; sessão terminada no logout |
| — | Estrutura base da interface responsiva e acessível: página base, navegação, ecrã de início de sessão e painel inicial com dados fictícios | Membro 3 | Interface a funcionar no computador e no telemóvel; contraste, etiquetas e navegação por teclado; erros de formulário explicam como corrigir |
| — | Testes iniciais (testes automáticos do frontend) e revisão de código | Todos | Script de testes executado com sucesso; Pull Requests revistos por outro membro |
| — | `processo.md` (Parte I) e registo da Sprint 1 | Membro 1 (coordenação); todos contribuem | Secções das atividades 1 a 8 revistas por todos; ficheiro da sprint atualizado |

**Previsão de trabalho por membro** (uma contribuição relevante por sprint, conforme a divisão de responsabilidades):

| Membro | Previsão para a sprint |
| --- | --- |
| Membro 1 | Requisitos, histórias de utilizador e critérios de aceitação; autenticação e permissões; coordenação do registo |
| Membro 2 | Repositório, quadro e iteração; definição das regras do quadro; revisão do modelo de dados |
| Membro 3 | Protótipo e interface base responsiva e acessível; ecrã de login e painel |
| Membro 4 | Diagrama de casos de uso; modelo de dados; testes iniciais |

## Reuniões diárias

### Dia 1 — 24/11/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 2 — 25/11/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 3 — 26/11/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 4 — 27/11/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

## Revisão da Sprint (Dia 4 — 27/11/2026)

- **O que foi demonstrado (incremento):** Implementação e validação das funcionalidades base de acesso, gestão de perfis e estruturação de turmas/turnos da Caderneta Digital. Histórias concluídas (100%):
  - PB01 — autenticação de utilizadores e validação de palavras-passe com hash (`Autenticacao.java`, `Seguranca.java`, `Utilizador.java`, `TestePB01.java`);
  - PB02 — gestão e atribuição de perfis de utilizador (`Perfis.java`, `TestePB02.java`);
  - PB03 — criação de turmas, edição de turnos e validação de duplicados (`Escola.java`, `TestePB03.java`).
  Nenhuma história ficou pendente; todos os testes unitários foram executados e aprovados antes dos respetivos merges.
- **Demonstração ao coordenador de turno (cliente)** — vídeo ou imagens enviados por WhatsApp, ou apresentação na aula: _(a preencher)_
- **Retorno recebido do cliente:** _(a preencher; se não houver retorno, o Product Owner representa o cliente e esse facto fica registado)_
- **Alterações ao Product Backlog (novos itens, repriorizações):** _(a preencher)_

## Retrospectiva da Sprint (Dia 4 — 27/11/2026)

- **O que correu bem:** Separação organizada do código por branches (`feature/PB01-...`, `feature/PB02-...`, `feature/PB03-...`) e validação obrigatória com testes unitários antes de cada Pull Request; rastreabilidade clara entre issues, quadro Kanban (Iteration 1) e Pull Requests.
- **O que pode melhorar:** Atualizar o estado dos cartões no quadro Kanban (In Progress / Done) no momento exato em que cada história começa ou termina, evitando atualizações retroativas; centralizar ou integrar as classes partilhadas numa estrutura única de projeto logo no início, evitando duplicar ficheiros auxiliares entre subpastas.
- **Ações de melhoria (com responsável e prazo):** Ações registadas para a Sprint 2: (1) mover a issue no quadro Kanban antes de criar a branch `feature/...`; (2) realizar o registo diário (Daily) de forma contínua durante o desenvolvimento das histórias. _(responsável e prazo a confirmar pela equipa)_
- **Revisão do «Desafio a vigiar»** (limite de trabalho em curso; ver `processo.md`, secção 6): _(a preencher)_
- **Alterações ao `processo.md` acordadas na retrospetiva:** _(a preencher)_

## Contribuições e revisões

| Membro | Contribuição relevante (código, testes ou documentação) | Revisão de código de um colega (PR) |
| --- | --- | --- |
| Membro 1 | _(a preencher)_ | _(a preencher)_ |
| Membro 2 | PB01, PB02 e PB03 — código e testes unitários (`Autenticacao.java`, `Seguranca.java`, `Utilizador.java`, `TestePB01.java`, `Perfis.java`, `TestePB02.java`, `Escola.java`, `TestePB03.java`) | _(a preencher)_ |
| Membro 3 | Aplicação web responsiva e acessível (HTML, CSS e JavaScript), testes automáticos (`tests/frontend-smoke.js`), manual do utilizador e relatório de testes, `processo.md` e planos das sprints | _(a preencher)_ |
| Membro 4 | _(a preencher)_ | _(a preencher)_ |

## Medidas de fluxo

Calculadas no fim da sprint a partir do quadro (ver `processo.md`, secção 8):

| Medida | Valor |
| --- | --- |
| Trabalho em curso máximo (coluna «Em curso») | _(a calcular no fim da sprint)_ |
| Débito (itens concluídos na sprint) | _(a calcular no fim da sprint)_ |
| Idade do item mais antigo ainda em curso | _(a calcular no fim da sprint)_ |
| Tempo de ciclo de três issues concluídas | _(a calcular no fim da sprint)_ |

## Fecho da sprint

- [ ] Todos os eventos registados no próprio dia (via Pull Request)
- [ ] Pelos menos uma contribuição relevante por membro e uma revisão de código por membro
- [ ] Versão funcional demonstrada na revisão
- [ ] Medidas de fluxo calculadas e interpretadas
- [x] Último commit etiquetado: `git tag sprint-1 && git push --tags`
