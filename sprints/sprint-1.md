# Sprint 1

## Planeamento

- Objectivo da sprint: autenticação por perfil
- Período: 20/12 a 23/12/2026
- Histórias: PB01, PB02, PB03
- Responsáveis: PB01 (Marinela), PB02 (Marinela), PB03 (Marinela)
 
## Revisão da Sprint (Sprint Review)

- Data: 22/12/2026
- Incremento entregue: Implementação e validação das funcionalidades base de acesso, gestão de perfis e estruturação de turmas/turnos da Caderneta Digital.
- Histórias concluídas (100%):
- PB01: Autenticação de utilizadores e validação de palavras-passe com hash (Autenticacao.java, Seguranca.java, Utilizador.java e TestePB01.java).
- PB02: Gestão e atribuição de perfis de utilizador (Perfis.java e TestePB02.java).
- PB03: Criação de turmas, edição de turnos e validação de duplicados (Escola.java e TestePB03.java).
- Pendências: Nenhuma história ficou pendente; todos os testes unitários foram executados e aprovados antes dos respetivos merges na develop.

## sRetrospectiva da Sprint (Sprint Retrospective)

- O que correu bem:
- Separação organizada do código por branches (feature/PB01-..., feature/PB02-..., feature/PB03-...) e validação obrigatória com testes unitários antes de cada Pull Request.
- Rastreabilidade clara entre issues, quadro Kanban (Iteration 1) e Pull Requests.
- O que pode melhorar:
- Atualizar o estado dos cartões no quadro Kanban (In Progress / Done) no momento exato em que cada história começa ou termina, evitando atualizações retroativas.
-Centralizar ou integrar as classes partilhadas numa estrutura única de projeto logo no início, evitando duplicar ficheiros auxiliares entre subpastas.
- Ações para a Sprint 2:
- Mover a issue no quadro Kanban antes de criar a branch feature/... na Bash.
- Realizar o registo diário (Daily) de forma contínua durante o desenvolvimento das histórias.