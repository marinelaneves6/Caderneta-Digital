# Casos de uso — Caderneta Digital do Coordenador de Turno

**Atores:** Coordenador de Turno, Professor e Direção (ver [requisitos.md](requisitos.md), secção 2).
**Âmbito:** aplicação web `src/frontend/` (protótipo local com dados fictícios).

## Diagrama de casos de uso

```mermaid
flowchart LR
  C([Coordenador de Turno])
  P([Professor])
  D([Direção])

  subgraph Sistema[Caderneta Digital do Coordenador de Turno]
    UC01(("UC01 Iniciar sessão"))
    UC02(("UC02 Terminar sessão"))
    UC03(("UC03 Consultar painel"))
    UC04(("UC04 Gerir turmas"))
    UC05(("UC05 Gerir alunos"))
    UC06(("UC06 Registar ocorrência"))
    UC07(("UC07 Consultar e filtrar ocorrências"))
    UC08(("UC08 Editar ocorrência"))
    UC09(("UC09 Eliminar ocorrência"))
    UC10(("UC10 Registar medida"))
    UC11(("UC11 Actualizar estado da medida"))
    UC12(("UC12 Eliminar medida"))
    UC13(("UC13 Consultar histórico do aluno"))
    UC14(("UC14 Repor dados de demonstração"))
  end

  C --> UC01
  P --> UC01
  D --> UC01
  C --> UC02
  P --> UC02
  D --> UC02
  C --> UC03
  P --> UC03
  D --> UC03
  C --> UC04
  C --> UC05
  C --> UC06
  P --> UC06
  C --> UC07
  P --> UC07
  D --> UC07
  C --> UC08
  P --> UC08
  C --> UC09
  C --> UC10
  C --> UC11
  C --> UC12
  C --> UC13
  P --> UC13
  D --> UC13
  UC01 -.-> UC14
  UC10 -.->|«extend»| UC06
```

> No diagrama, as elipses representam os casos de uso e as setas contínuas a participação do ator.
> - **UC10 «extend» UC06:** o registo de medida pode ser iniciado a partir do detalhe da ocorrência (aberto por UC06 ou UC07), com a ocorrência e os alunos pré-seleccionados.

## Descrição dos casos de uso

| UC | Nome | Actores | Pré-condição | Fluxo principal (resumo) | Excepções / regras |
| --- | --- | --- | --- | --- | --- |
| UC01 | Iniciar sessão | Todos | Nenhuma | O utilizador abre a aplicação, introduz e-mail e palavra-passe (ou usa uma conta de demonstração) e prime «Entrar»; é encaminhado para o painel. | Credenciais erradas: mensagem que explica o que verificar; campos vazios: validação. |
| UC02 | Terminar sessão | Todos | Sessão iniciada | Prime «Terminar sessão» na barra lateral; regressa ao ecrã de login. | — |
| UC03 | Consultar painel | Todos | Sessão iniciada | Vê indicadores (ocorrências por resolver, medidas em acompanhamento, alunos, turmas), últimas ocorrências, medidas a acompanhar e gráfico por tipo; clica num cartão para abrir o módulo. | — |
| UC04 | Gerir turmas | Coordenador | Sessão iniciada | Lista turmas; cria ou edita através do modal (nome, curso, classe, turno, ano letivo, sala); elimina com confirmação. | Nome repetido ou com menos de 3 caracteres; ano letivo fora de `AAAA/AAAA`; eliminação bloqueada se a turma tiver alunos (indica quantos). |
| UC05 | Gerir alunos | Coordenador | Existe pelo menos uma turma | Lista e filtra alunos; cria ou edita aluno e encarregado; elimina com confirmação. | Nome com menos de 3 caracteres; data de nascimento futura; telefone sem 9 dígitos; e-mail inválido; eliminação bloqueada se houver ocorrências ou medidas do aluno. |
| UC06 | Registar ocorrência | Coordenador, Professor | Sessão iniciada; existe pelo menos um aluno | Preenche assunto, tipo, gravidade, estado, data, hora, local, descrição, testemunhas e intervenientes; selecciona um ou mais alunos (com filtro por turma/nome); grava e é aberto o detalhe. | Campos obrigatórios em falta; data futura; descrição com menos de 10 caracteres; nenhum aluno seleccionado. |
| UC07 | Consultar e filtrar ocorrências | Todos | Sessão iniciada | Pesquisa por texto e filtra por estado, gravidade e tipo; abre o detalhe de uma ocorrência. | Sem resultados: mensagem clara; lista ordenada da mais recente para a mais antiga. |
| UC08 | Editar ocorrência | Coordenador, Professor | Ocorrência existente | Abre o formulário preenchido, altera os dados e grava. | As mesmas validações de UC06. |
| UC09 | Eliminar ocorrência | Coordenador | Ocorrência existente | Pede confirmação, avisando que as medidas associadas também são eliminadas; remove a ocorrência e as medidas em cascata. | — |
| UC10 | Registar medida | Coordenador | Existe pelo menos uma ocorrência | Escolhe a ocorrência, os alunos abrangidos (entre os alunos da ocorrência), tipo, estado, data de aplicação, prazo, responsável e descrição; grava. Pode ser iniciado no detalhe da ocorrência com pré-selecção. | Nenhum aluno seleccionado; prazo anterior à data; descrição com menos de 5 caracteres; campos obrigatórios em falta. |
| UC11 | Actualizar estado da medida | Coordenador | Medida existente | Altera o estado na lista (ex.: «Cumprida»); a data de cumprimento é registada automaticamente e os filtros activos são reaplicados. | — |
| UC12 | Eliminar medida | Coordenador | Medida existente | Pede confirmação e elimina a medida. | — |
| UC13 | Consultar histórico do aluno | Todos | Sessão iniciada | Escolhe o aluno (agrupado por turma) ou chega pelo ícone «Histórico»/ligação numa ocorrência; vê dados do aluno e do encarregado, contadores e a linha do tempo (ocorrências e medidas, da mais recente para a mais antiga); pode trocar de aluno. | — |
| UC14 | Repor dados de demonstração | Visitante (ecrã de login) | Nenhuma | Prime «Repor dados de demonstração»; os dados fictícios originais são restaurados. | — |

## Correspondência com o código

| UC | Ecrã / rota | Ficheiro |
| --- | --- | --- |
| UC01, UC02, UC14 | `#/login` | `js/views/login.js`, `js/auth.js` |
| UC03 | `#/` | `js/views/dashboard.js` |
| UC04 | `#/turmas` | `js/views/turmas.js` |
| UC05 | `#/alunos` | `js/views/alunos.js` |
| UC06, UC08 | `#/ocorrencias/nova`, `#/ocorrencias/:id/editar` | `js/views/ocorrencias.js` |
| UC07, UC09 | `#/ocorrencias`, `#/ocorrencias/:id` | `js/views/ocorrencias.js` |
| UC10–UC12 | `#/medidas` (e modal no detalhe da ocorrência) | `js/views/medidas.js`, `js/views/ocorrencias.js` |
| UC13 | `#/historico`, `#/historico/:alunoId` | `js/views/historico.js` |
