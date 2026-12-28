# Sprint 2 — Gestão administrativa e alunos

| | |
| --- | --- |
| **Sprint** | 2 de 5 |
| **Semanas simuladas** | 3 e 4 |
| **Datas** | 28 de novembro a 1 de dezembro de 2026 (4 dias reais) |
| **Responsável pelo registo** | Membro 2 (Scrum Master) |
| **Etiqueta Git** | `sprint-2` (a criar no último commit da sprint) |

## Objetivo da Sprint

No fim da Sprint 2, o coordenador de turno consegue gerir turnos, cursos, classes e turmas e registar, consultar e editar alunos com os respetivos encarregados de educação, com os dados guardados localmente e as ações de gestão visíveis apenas para o seu perfil.

## Planeamento da Sprint (Dia 1 — 28/11/2026)

Itens escolhidos para o Sprint Backlog. Cada item corresponde a uma issue no GitHub; o número da issue é acrescentado à tabela quando for criada.

| # | Item | Responsável | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| — | Estrutura de dados de turmas, alunos e encarregados de educação, com as relações entre turmas e alunos | Membro 4 | Modelo implementado e documentado; alunos associados a uma turma; dados persistem entre sessões |
| — | Módulo de turmas: listagem e criação/edição (nome, curso, classe, turno, sala, ano letivo) | Membro 2 | Lista com curso, classe, turno, sala e número de alunos; formulário valida nome (mínimo 3 caracteres, sem duplicados) e ano letivo `AAAA/AAAA`; erros explicam como corrigir |
| — | Eliminação de turma com confirmação e bloqueio quando há alunos associados | Membro 2 | Pede confirmação; se a turma tiver alunos, mostra aviso com o número de alunos e não elimina |
| #14 | Lista de alunos com pesquisa (nome, número ou encarregado) e filtro por turma | Membro 3 | Pesquisa e filtro combinam-se; mensagem clara quando não há resultados; ordenação por turma e nome |
| #14 | Formulário de aluno e encarregado de educação (registo e edição) acessível | Membro 3 | Campos obrigatórios e formatos validados (data de nascimento não futura, telefone com 9 dígitos, e-mail opcional válido); resumo de erros focado com ligação a cada campo |
| #14 | Eliminação de aluno com confirmação e bloqueio quando tem ocorrências ou medidas | Membro 1 | Pede confirmação; se existir histórico, explica que deve ser preservado e não elimina |
| — | Permissões na interface: ações de gestão de turmas e alunos visíveis apenas para o Coordenador de Turno | Membro 1 | Direção e Professor não veem botões de criar, editar ou eliminar turmas e alunos |
| — | Painel: indicadores de alunos e turmas atualizados a partir dos dados reais | Membro 3 | Os cartões do painel refletem o número de alunos e turmas registados e abrem o módulo correspondente |
| — | Testes dos módulos de turmas e alunos e revisão de código | Todos | Verificações automáticas e manuais dos fluxos de criar, editar, eliminar e bloquear; Pull Requests revistos por outro membro |
| — | Manual do utilizador (turmas e alunos) e registo da Sprint 2 | Membro 2 (coordenação); todos contribuem | Secções de turmas e alunos no README; ficheiro da sprint atualizado |

**Previsão de trabalho por membro** (uma contribuição relevante por sprint, conforme a divisão de responsabilidades):

| Membro | Previsão para a sprint |
| --- | --- |
| Membro 1 | Permissões de turmas e alunos na interface; bloqueio da eliminação de alunos com histórico; revisão de requisitos |
| Membro 2 | Módulo de turmas (listagem, criação, edição, eliminação); coordenação do registo e das evidências |
| Membro 3 | Lista de alunos com filtros; formulário de aluno e encarregado; indicadores do painel |
| Membro 4 | Estrutura de dados de turmas, alunos e encarregados; testes e revisão de código |

## Reuniões diárias

### Dia 1 — 28/11/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 2 — 29/11/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 3 — 30/11/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

### Dia 4 — 01/12/2026

| Membro | O que fiz | O que vou fazer | Impedimentos |
| --- | --- | --- | --- |
| Membro 1 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 2 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 3 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |
| Membro 4 | _(a registar no dia)_ | _(a registar no dia)_ | _(a registar no dia)_ |

## Revisão da Sprint (Dia 4 — 01/12/2026)

- **O que foi demonstrado (incremento):** _(a preencher)_
- **Demonstração ao coordenador de turno (cliente)** — vídeo ou imagens enviados por WhatsApp, ou apresentação na aula: _(a preencher)_
- **Retorno recebido do cliente:** _(a preencher; se não houver retorno, o Product Owner representa o cliente e esse facto fica registado)_
- **Alterações ao Product Backlog (novos itens, repriorizações):** _(a preencher)_

## Retrospectiva da Sprint (Dia 4 — 01/12/2026)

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
- [ ] Último commit etiquetado: `git tag sprint-2 && git push --tags`
