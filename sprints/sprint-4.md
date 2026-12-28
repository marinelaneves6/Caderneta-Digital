# Sprint 4 — Medidas aplicadas e histórico do aluno

| | |
| --- | --- |
| **Sprint** | 4 de 5 |
| **Semanas simuladas** | 7 e 8 |
| **Datas** | 6 a 9 de dezembro de 2026 (4 dias reais) |
| **Responsável pelo registo** | Membro 4 (Developer — Lógica e Dados) |
| **Etiqueta Git** | `sprint-4` (a criar no último commit da sprint) |

## Objetivo da Sprint

No fim da Sprint 4, o coordenador de turno consegue registar e acompanhar as medidas aplicadas às ocorrências e consultar o histórico individual de cada aluno, com as ocorrências e as medidas apresentadas por ordem cronológica.

## Planeamento da Sprint (Dia 1 — 06/12/2026)

Itens escolhidos para o Sprint Backlog. Cada item corresponde a uma issue no GitHub; o número da issue é acrescentado à tabela quando for criada.

| # | Item | Responsável | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| #10 | Estrutura de dados de medidas e relação com ocorrências e alunos; operações de criar, atualizar, consultar e eliminar | Membro 4 | Medida guarda ocorrência, alunos abrangidos, tipo, estado, data, prazo, responsável, descrição e data de cumprimento; uma medida pode abranger vários alunos da ocorrência |
| #10 | Registo de medida: ocorrência, alunos abrangidos, tipo, estado, data de aplicação, prazo, responsável e descrição | Membro 4 | Exige pelo menos um aluno, tipo e descrição (mínimo 5 caracteres); prazo igual ou posterior à data; modal acessível com resumo de erros focado |
| #10 | Registo de medida a partir do detalhe da ocorrência, com a ocorrência e os alunos pré-selecionados | Membro 3 | O botão «Registar medida» abre o formulário com a ocorrência e os alunos já escolhidos; a nova medida aparece de imediato no detalhe |
| #10 | Lista de medidas com pesquisa e filtros por estado e tipo | Membro 2 | Filtros combinam-se; colunas mostram tipo, alunos, ocorrência, data, prazo, estado e ações |
| #13 | Acompanhamento das medidas: alteração rápida do estado na tabela e registo automático da data de cumprimento | Membro 2 | Mudar o estado para «Cumprida» regista a data de cumprimento e atualiza o indicador visual; filtros ativos são reaplicados |
| — | Permissões: apenas o Coordenador de Turno regista, edita, altera o estado ou elimina medidas | Membro 1 | Professor e Direção não veem ações de gestão de medidas; Coordenador vê todas |
| #11 | Histórico do aluno: seleção do aluno (agrupada por turma) e linha do tempo de ocorrências e medidas | Membro 4 | Mostra dados do aluno e do encarregado, contadores e linha do tempo em ordem cronológica inversa; ligação para cada ocorrência; seletor para trocar de aluno |
| — | Testes dos fluxos de medidas e histórico e revisão de código | Todos | Verificações automáticas e manuais dos critérios de aceitação; Pull Requests revistos por outro membro |
| — | Manual do utilizador (medidas e histórico) e registo da Sprint 4 | Membro 4 (coordenação); todos contribuem | Secções de medidas e histórico no README; ficheiro da sprint atualizado |

**Previsão de trabalho por membro** (uma contribuição relevante por sprint, conforme a divisão de responsabilidades):

| Membro | Previsão para a sprint |
| --- | --- |
| Membro 1 | Permissões de medidas na interface; validação dos fluxos com o coordenador de turno |
| Membro 2 | Lista de medidas com filtros e alteração rápida de estado; apoio às evidências |
| Membro 3 | Registo de medida a partir do detalhe da ocorrência e revisão de acessibilidade dos formulários |
| Membro 4 | Estrutura de dados de medidas, registo de medida e linha do tempo do histórico do aluno |

## Reuniões diárias

### Dia 1 — 06/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 2 — 07/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 3 — 08/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 4 — 09/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

## Revisão da Sprint (Dia 4 — 09/12/2026)

- **O que foi demonstrado (incremento):** _(a preencher)_
- **Demonstração ao coordenador de turno (cliente)** — vídeo ou imagens enviados por WhatsApp, ou apresentação na aula: _(a preencher)_
- **Retorno recebido do cliente:** _(a preencher; se não houver retorno, o Product Owner representa o cliente e esse facto fica registado)_
- **Alterações ao Product Backlog (novos itens, repriorizações):** _(a preencher)_

## Retrospectiva da Sprint (Dia 4 — 09/12/2026)

- **O que correu bem:** _(a preencher)_
- **O que pode melhorar:** _(a preencher)_
- **Ações de melhoria (com responsável e prazo):** _(a preencher)_
- **Revisão do «Desafio a vigiar»** (limite de trabalho em curso; ver `processo.md`, secção 6): _(a preencher)_
- **Alterações ao `processo.md` acordadas na retrospetiva:** _(a preencher)_

## Contribuições e revisões

| Membro | Contribuição relevante (código, testes ou documentação) | Revisão de código de um colega (PR) |
| --- | --- | --- |
| Membro 1 | _(a preencher)_ | _(a preencher)_ |
| Membro 2 | _(a preencher)_ | _(a preencher)_ |
| Membro 3 | _(a preencher)_ | _(a preencher)_ |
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
- [ ] Último commit etiquetado: `git tag sprint-4 && git push --tags`
