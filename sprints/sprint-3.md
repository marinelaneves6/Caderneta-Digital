# Sprint 3 — Ocorrências escolares

| | |
| --- | --- |
| **Sprint** | 3 de 5 |
| **Semanas simuladas** | 5 e 6 |
| **Datas** | 2 a 5 de dezembro de 2026 (4 dias reais) |
| **Responsável pelo registo** | Membro 3 (Developer — Interface e Experiência) |
| **Etiqueta Git** | `sprint-3` (a criar no último commit da sprint) |

## Objetivo da Sprint

No fim da Sprint 3, o coordenador de turno e o professor conseguem registar ocorrências escolares associando vários alunos à mesma ocorrência, e consultar, filtrar, editar e eliminar ocorrências de acordo com o perfil de cada utilizador.

## Planeamento da Sprint (Dia 1 — 02/12/2026)

Itens escolhidos para o Sprint Backlog. Cada item corresponde a uma issue no GitHub; o número da issue é acrescentado à tabela quando for criada.

| # | Item | Responsável | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| — | Estrutura de dados de ocorrências e relação com vários alunos; operações de criar, atualizar, consultar e eliminar | Membro 4 | Ocorrência guarda assunto, tipo, gravidade, estado, data, hora, local, descrição, testemunhas, intervenientes e lista de alunos; eliminar remove também as medidas associadas |
| #16 | Lista de ocorrências com pesquisa e filtros por estado, gravidade e tipo | Membro 3 | Filtros combinam-se; mensagem clara quando não há resultados; ordenação da mais recente para a mais antiga |
| #15 | Formulário de nova ocorrência com validação acessível | Membro 3 | Campos obrigatórios validados (assunto, tipo, gravidade, estado, data não futura, hora, local, descrição com mínimo 10 caracteres); resumo de erros focado com ligação a cada campo |
| #15 | Seção «Alunos envolvidos»: associação de vários alunos à mesma ocorrência | Membro 4 | Seleção múltipla com filtro por turma e por nome; contador de alunos selecionados; exige pelo menos um aluno |
| #16 | Página de detalhe da ocorrência | Membro 3 | Mostra dados, descrição, alunos envolvidos (com ligação ao histórico), testemunhas, intervenientes e medidas associadas |
| #16 | Edição e eliminação de ocorrências com permissões por perfil | Membro 1 | Coordenador e Professor criam e editam; só o Coordenador elimina; confirmação antes de eliminar, com aviso das medidas associadas; Direção só consulta |
| — | Mensagem de permissão negada em `#/ocorrencias/nova` para perfis sem autorização | Membro 1 | Direção não acede ao formulário e vê uma página «Sem permissão» com regresso ao painel |
| — | Testes dos fluxos de ocorrências (criar, editar, filtrar, eliminar) e revisão de código | Todos | Verificações automáticas e manuais dos critérios de aceitação; Pull Requests revistos por outro membro |
| — | Manual do utilizador (ocorrências) e registo da Sprint 3 | Membro 3 (coordenação); todos contribuem | Secção de ocorrências no README; ficheiro da sprint atualizado |

**Previsão de trabalho por membro** (uma contribuição relevante por sprint, conforme a divisão de responsabilidades):

| Membro | Previsão para a sprint |
| --- | --- |
| Membro 1 | Permissões de criar/editar/eliminar ocorrências e bloco «Sem permissão»; revisão de critérios com o Product Owner |
| Membro 2 | Apoio à revisão dos fluxos no quadro e à ligação issues–PRs; revisão de código |
| Membro 3 | Lista de ocorrências, formulário de nova ocorrência e página de detalhe |
| Membro 4 | Estrutura de dados de ocorrências, associação de vários alunos e eliminação em cascata das medidas |

## Reuniões diárias

### Dia 1 — 02/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 2 — 03/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |

| Membro 1 | Testei a PB05, PB07 e PB08 (#18, #22, #23), abri os PRs e revi o PR #32 | Acompanhar a revisão e o merge dos meus PRs | Falta o Java no meu PC para executar o código da PB04 |

| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 3 — 30/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 4 — 05/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

## Revisão da Sprint (Dia 4 — 05/12/2026)

- **O que foi demonstrado (incremento):** _(a preencher)_
- **Demonstração ao coordenador de turno (cliente)** — vídeo ou imagens enviados por WhatsApp, ou apresentação na aula: _(a preencher)_
- **Retorno recebido do cliente:** _(a preencher; se não houver retorno, o Product Owner representa o cliente e esse facto fica registado)_
- **Alterações ao Product Backlog (novos itens, repriorizações):** _(a preencher)_

## Retrospectiva da Sprint (Dia 4 — 05/12/2026)

- **O que correu bem:** _(a preencher)_
- **O que pode melhorar:** _(a preencher)_
- **Ações de melhoria (com responsável e prazo):** _(a preencher)_
- **Revisão do «Desafio a vigiar»** (limite de trabalho em curso; ver `processo.md`, secção 6): _(a preencher)_
- **Alterações ao `processo.md` acordadas na retrospetiva:** _(a preencher)_

## Contribuições e revisões

| Membro | Contribuição relevante (código, testes ou documentação) | Revisão de código de um colega (PR) |
| --- | --- | --- |
| Membro 1 | Testes e documentação da PB05, PB07 e PB08 (PR #33, #34, #35) | Revisão do PR #32 (PB04) |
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
- [ ] Último commit etiquetado: `git tag sprint-3 && git push --tags`
