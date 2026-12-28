# Modelo de dados — Caderneta Digital do Coordenador de Turno

**Implementação actual:** armazenamento local no navegador (`localStorage`), sem backend. Chaves usadas: `caderneta.db.v1` (base de dados: colecções `users`, `turmas`, `alunos`, `ocorrencias`, `medidas` e catálogo `meta`) e `caderneta.session.v1` (id do utilizador com sessão iniciada). Código: `js/store.js`, `js/seed.js`, `js/auth.js`.

## Diagrama entidade-relação

```mermaid
erDiagram
  TURMA ||--o{ ALUNO : "tem (turmaId)"
  ALUNO ||--|| ENCARREGADO : "tem (embutido)"
  ALUNO }o--o{ OCORRENCIA : "envolvido (alunos[])"
  OCORRENCIA ||--o{ MEDIDA : "origina (ocorrenciaId)"
  MEDIDA }o--o{ ALUNO : "abrange (alunoIds[])"
  UTILIZADOR ||--o{ OCORRENCIA : "registadoPor"
  UTILIZADOR ||--o{ MEDIDA : "registadoPor"
```

- `TURMA 1 ── N ALUNO` — cada aluno pertence a exactamente uma turma (`turmaId`).
- `ENCARREGADO` é um objecto embutido em cada aluno (1 para 1), sem colecção própria.
- `OCORRENCIA N ── M ALUNO` — a ocorrência guarda a lista `alunos[]` com os ids dos alunos envolvidos (pelo menos um).
- `OCORRENCIA 1 ── N MEDIDA` — cada medida pertence a uma ocorrência (`ocorrenciaId`).
- `MEDIDA N ── M ALUNO` — a medida guarda `alunoIds[]` com os alunos abrangidos, que têm de ser alunos da ocorrência.
- `UTILIZADOR 1 ── N OCORRENCIA/MEDIDA` — `registadoPor` guarda o id de quem registou.

## Entidades e campos

### Utilizador (`users`)

| Campo | Tipo | Obrigatório | Regras |
| --- | --- | --- | --- |
| `id` | texto | sim | Gerado automaticamente (prefixo `u`) |
| `nome` | texto | sim | Nome apresentado na barra lateral |
| `email` | texto | sim | Usado no login (comparado sem distinguir maiúsculas) |
| `password` | texto | sim | Palavra-passe de demonstração (texto simples — apenas dados fictícios; ver Limitações) |
| `perfil` | enum | sim | `coordenador` · `professor` · `direcao` |
| `ativo` | booleano | não | Se `false`, o login é recusado |

### Turma (`turmas`)

| Campo | Tipo | Obrigatório | Regras |
| --- | --- | --- | --- |
| `id` | texto | sim | Gerado automaticamente (prefixo `t`) |
| `nome` | texto | sim | Mínimo 3 caracteres; não pode repetir outra turma |
| `curso` | enum | sim | Lista `meta.cursos` |
| `classe` | enum | sim | Lista `meta.classes` (`10ª` … `13ª`) |
| `turno` | enum | sim | Lista `meta.turnos` (`Manhã`, `Tarde`) |
| `sala` | texto | não | — |
| `anoLetivo` | texto | sim | Formato `AAAA/AAAA` (ex.: `2026/2027`) |

### Aluno (`alunos`)

| Campo | Tipo | Obrigatório | Regras |
| --- | --- | --- | --- |
| `id` | texto | sim | Gerado automaticamente (prefixo `a`) |
| `nome` | texto | sim | Nome completo, mínimo 3 caracteres |
| `numero` | texto | sim | Número do aluno na turma |
| `turmaId` | referência → `turmas.id` | sim | Tem de existir pelo menos uma turma para registar alunos |
| `dataNascimento` | data (`AAAA-MM-DD`) | sim | Não pode estar no futuro |
| `encarregado.nome` | texto | sim | — |
| `encarregado.parentesco` | enum | sim | Lista `meta.parentescos` |
| `encarregado.telefone` | texto | sim | 9 dígitos (ex.: `923 000 101`) |
| `encarregado.email` | texto | não | Se preenchido, tem de ser um e-mail válido |

### Ocorrência (`ocorrencias`)

| Campo | Tipo | Obrigatório | Regras |
| --- | --- | --- | --- |
| `id` | texto | sim | Gerado automaticamente (prefixo `o`) |
| `assunto` | texto | sim | Mínimo 3 caracteres |
| `tipo` | enum | sim | Lista `meta.tiposOcorrencia` |
| `gravidade` | enum | sim | `Leve` · `Moderada` · `Grave` |
| `estado` | enum | sim | `Aberta` · `Em acompanhamento` · `Resolvida` |
| `data` | data (`AAAA-MM-DD`) | sim | Não pode estar no futuro |
| `hora` | hora (`HH:MM`) | sim | — |
| `local` | enum | sim | Lista `meta.locais` |
| `descricao` | texto | sim | Mínimo 10 caracteres |
| `alunos` | lista de referências → `alunos.id` | sim | Pelo menos um aluno envolvido |
| `testemunhas` | texto | não | — |
| `intervenientes` | texto | não | — |
| `registadoPor` | referência → `users.id` | sim | Utilizador com sessão (Coordenador ou Professor) |
| `criadoEm` | data e hora ISO | sim | Preenchido no registo |

### Medida (`medidas`)

| Campo | Tipo | Obrigatório | Regras |
| --- | --- | --- | --- |
| `id` | texto | sim | Gerado automaticamente (prefixo `m`) |
| `ocorrenciaId` | referência → `ocorrencias.id` | sim | Ocorrência a que a medida respeita |
| `alunoIds` | lista de referências → `alunos.id` | sim | Pelo menos um; escolhidos entre os alunos da ocorrência |
| `tipo` | enum | sim | Lista `meta.tiposMedida` |
| `descricao` | texto | sim | Mínimo 5 caracteres |
| `data` | data (`AAAA-MM-DD`) | sim | Data de aplicação |
| `prazo` | data (`AAAA-MM-DD`) | sim | Igual ou posterior a `data` |
| `estado` | enum | sim | `Pendente` · `Em cumprimento` · `Cumprida` · `Incumprida` |
| `responsavel` | texto | sim | Pessoa ou órgão responsável pelo cumprimento |
| `registadoPor` | referência → `users.id` | sim | Utilizador com sessão (Coordenador) |
| `cumpridaEm` | data (`AAAA-MM-DD`) | não | Registada automaticamente quando o estado passa a `Cumprida` |

### Catálogo `meta` (listas de referência)

`cursos`, `classes`, `turnos`, `tiposOcorrencia`, `gravidades`, `estadosOcorrencia`, `locais`, `tiposMedida`, `estadosMedida`, `parentescos`.

## Regras de integridade e eliminação

| Regra | Comportamento |
| --- | --- |
| Eliminar turma com alunos | Bloqueado; a mensagem indica quantos alunos estão associados |
| Eliminar aluno com ocorrências ou medidas | Bloqueado; preserva o histórico |
| Eliminar ocorrência | Remove também as medidas associadas (cascata), após confirmação |
| Eliminar medida | Permitido ao Coordenador, após confirmação |
| Abrangência da medida | Só pode incluir alunos da ocorrência escolhida |
| Estado da medida = `Cumprida` | `cumpridaEm` é preenchida automaticamente com a data do dia |
| Persistência | Toda a operação `add`/`update`/`remove` grava imediatamente em `localStorage` |
| Dados corrompidos | Se o conteúdo guardado não for válido, a aplicação recomeça a partir dos dados de demonstração |
| Repor dados | Remove `caderneta.db.v1` e volta a carregar os dados fictícios iniciais |

## Dados de demonstração (`seed.js`)

| Colecção | Registos | Nota |
| --- | --- | --- |
| `users` | 3 | Coordenador (`coordenador@escola.ao`), Professor (`professor@escola.ao`), Direção (`direcao@escola.ao`) |
| `turmas` | 4 | 10ª Informática A, 11ª Electrónica B, 12ª Mecânica A, 10ª Contabilidade B |
| `alunos` | 14 | Distribuídos pelas 4 turmas, cada um com encarregado |
| `ocorrencias` | 6 | Vários tipos, gravidades e estados; uma com 3 alunos envolvidos |
| `medidas` | 6 | Vários tipos e estados; duas por ocorrência na `o1` |

Todos os nomes, contactos e situações são fictícios (Lei n.º 22/11).

## Evolução prevista

O modelo foi desenhado para migrar 1:1 para uma base de dados relacional (SQL) quando existir backend, substituindo as listas de ids por tabelas de associação (`ocorrencia_alunos`, `medida_alunos`) e as chaves `localStorage` por tabelas. Nessa altura as palavras-passe devem ser guardadas com sal e hash — como já faz o protótipo Java da Sprint 1 (`sprint1-historias/pb02/src/Seguranca.java`, PBKDF2) — e a sessão deve passar a usar autenticação do servidor.
