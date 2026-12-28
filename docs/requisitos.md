# Documento de requisitos — Caderneta Digital do Coordenador de Turno

**Projecto:** Caderneta Digital do Coordenador de Turno — Engenharia de Software I, Lab #02 (ISPTEC, 2026/2027).
**Fontes:** enunciado do laboratório, [processo.md](../processo.md), [sprints/](../sprints/) e a implementação em [src/frontend/](../src/frontend/).
**Versão actual:** aplicação web estática (HTML, CSS e JavaScript), sem instalação nem compilação; os dados ficam no `localStorage` do navegador. Todos os dados de demonstração são fictícios (Lei n.º 22/11).

## 1. Âmbito e objectivo

O produto destina-se à coordenação de turno de uma escola e permite:

- registar e acompanhar **ocorrências escolares**, associando vários alunos à mesma ocorrência e registando testemunhas e intervenientes;
- registar e acompanhar as **medidas aplicadas** às ocorrências, por aluno;
- gerir **turmas** e **alunos** (com o respectivo encarregado de educação);
- consultar o **histórico individual** de cada aluno (ocorrências e medidas em linha do tempo);
- controlar o acesso por **perfil** (Coordenador de Turno, Professor e Direção).

## 2. Actores e perfis

| Actor | Descrição | Permissões |
| --- | --- | --- |
| **Coordenador de Turno** | Utilizador principal do sistema; gere a informação do turno. | Gerir turmas e alunos (criar, editar, eliminar); criar, editar e eliminar ocorrências; registar, editar, actualizar o estado e eliminar medidas; consultar todos os módulos |
| **Professor** | Docente que comunica ocorrências. | Criar e editar ocorrências; consultar os restantes módulos (sem gestão) |
| **Direção** | Perfil de acompanhamento. | Apenas consulta |

### Matriz de permissões

| Acção | Coordenador | Professor | Direção |
| --- | :-: | :-: | :-: |
| Iniciar / terminar sessão, consultar painel | Sim | Sim | Sim |
| Consultar turmas, alunos, ocorrências, medidas e histórico | Sim | Sim | Sim |
| Criar, editar e eliminar turmas e alunos | Sim | Não | Não |
| Criar e editar ocorrências | Sim | Sim | Não |
| Eliminar ocorrências | Sim | Não | Não |
| Registar, editar, actualizar o estado e eliminar medidas | Sim | Não | Não |

Quando um perfil sem permissão tenta abrir directamente um endereço de gestão (ex.: `#/ocorrencias/nova`), a aplicação mostra a página «Sem permissão» com regresso ao painel e não apresenta botões de gestão.

## 3. Requisitos funcionais

Legenda: **PB** = história do Product Backlog do grupo; **S** = sprint em que foi planeada.

### 3.1 Acesso e perfis (Sprint 1)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF01 | PB01 | Iniciar sessão com e-mail e palavra-passe. | Credenciais válidas abrem o painel; credenciais erradas são recusadas com mensagem que explica o que verificar; a sessão mantém-se ao recarregar; o ecrã de login mostra contas de demonstração e permite mostrar/ocultar a palavra-passe. |
| RF02 | PB02 | Perfis e controlo de acesso. | Cada perfil vê apenas as acções permitidas (matriz da secção 2); a verificação é feita na interface (botões) e no encaminhamento (página «Sem permissão»). |
| RF03 | PB01 | Terminar sessão. | O botão «Terminar sessão» encerra a sessão e regressa ao ecrã de login. |
| RF04 | PB01 | Repor dados de demonstração. | O botão no ecrã de login repõe os dados fictícios originais. |

### 3.2 Painel (Sprint 2)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF05 | — | Painel com indicadores e resumos. | Mostra ocorrências por resolver, medidas em acompanhamento, total de alunos e de turmas; últimas ocorrências; medidas a acompanhar; gráfico de ocorrências por tipo; os cartões abrem o módulo correspondente. |

### 3.3 Turmas (Sprint 2)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF06 | PB03 | Listar turmas. | Colunas: nome, curso, classe, turno, sala, número de alunos e acções. |
| RF07 | PB03 | Criar e editar turma (Coordenador). | Campos: nome (mínimo 3 caracteres, sem duplicados), curso, classe, turno e ano letivo no formato `AAAA/AAAA` (obrigatórios); sala (opcional). Erros listados num resumo focado, com ligação a cada campo. |
| RF08 | PB03 | Eliminar turma (Coordenador). | Pede confirmação; é bloqueada se a turma tiver alunos associados, indicando quantos. |

### 3.4 Alunos e encarregados (Sprint 2)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF09 | PB04 | Listar, pesquisar e filtrar alunos. | Pesquisa por nome, número ou encarregado; filtro por turma; pesquisa e filtro combinam-se; mensagem clara quando não há resultados; acção «Histórico» em cada linha. |
| RF10 | PB04 | Criar e editar aluno com encarregado (Coordenador). | Aluno: nome completo (mínimo 3 caracteres), número, turma e data de nascimento (não pode estar no futuro). Encarregado: nome, parentesco, telefone (9 dígitos) e e-mail (opcional, mas válido se preenchido). |
| RF11 | PB04 | Eliminar aluno (Coordenador). | Pede confirmação; é bloqueada se o aluno tiver ocorrências ou medidas, para preservar o histórico. |

### 3.5 Ocorrências (Sprint 3)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF12 | PB05 | Registar ocorrência (Coordenador e Professor). | Campos: assunto (mínimo 3 caracteres), tipo, gravidade, estado, data (não pode estar no futuro), hora, local, descrição (mínimo 10 caracteres), testemunhas e intervenientes (opcionais). Secção «Alunos envolvidos» com selecção múltipla, filtro por turma e por nome, contador de seleccionados e pelo menos um aluno obrigatório. |
| RF13 | PB06 | Listar e filtrar ocorrências. | Pesquisa e filtros por estado, gravidade e tipo (combináveis); ordenação da mais recente para a mais antiga; mensagem clara quando não há resultados. |
| RF14 | PB09 | Detalhe da ocorrência com testemunhas e intervenientes. | Apresenta os dados, a descrição, os alunos envolvidos (com ligação ao histórico), as testemunhas, os intervenientes e as medidas associadas. |
| RF15 | PB06 | Editar ocorrência (Coordenador e Professor). | Reabre o formulário preenchido; as mesmas validações de RF12. |
| RF16 | PB06 | Eliminar ocorrência (Coordenador). | Pede confirmação e avisa que as medidas associadas também são eliminadas; a eliminação remove as medidas em cascata. |

### 3.6 Medidas (Sprint 4)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF17 | PB07 | Registar e editar medida (Coordenador). | Campos: ocorrência, alunos abrangidos (pelo menos um, escolhidos entre os alunos da ocorrência), tipo, estado, data de aplicação, prazo (igual ou posterior à data), responsável e descrição (mínimo 5 caracteres). Pode ser iniciado a partir do detalhe da ocorrência, com ocorrência e alunos pré-seleccionados. |
| RF18 | PB07 | Listar e filtrar medidas. | Pesquisa e filtros por estado e tipo; colunas: tipo, alunos, ocorrência, data, prazo, estado e acções. |
| RF19 | PB10 | Acompanhar o cumprimento das medidas (Coordenador). | Alteração do estado directamente na tabela; ao marcar como «Cumprida» é registada automaticamente a data de cumprimento; os filtros activos são reaplicados. |
| RF20 | PB07 | Eliminar medida (Coordenador). | Pede confirmação. |

### 3.7 Histórico do aluno (Sprint 4)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF21 | PB08 | Histórico individual do aluno. | Escolha do aluno (agrupado por turma) ou ligação a partir da lista de alunos/detalhe da ocorrência; dados do aluno e do encarregado; contadores de ocorrências e medidas; linha do tempo da mais recente para a mais antiga, com ligação para cada ocorrência; selector para trocar de aluno. |

### 3.8 Consolidação (Sprint 5)

| ID | PB | Requisito | Critérios de aceitação (resumo) |
| --- | --- | --- | --- |
| RF22 | — | Acessibilidade, responsividade e testes finais. | Menu móvel (☰) e tabelas com deslocamento horizontal em ecrãs pequenos; teclado, foco visível, `Esc` nos modais; testes automáticos e manuais executados (ver [README](../README.md), «Relatório de testes»). |

## 4. Requisitos não funcionais

| ID | Categoria | Requisito | Verificação |
| --- | --- | --- | --- |
| RNF01 | Acessibilidade (WCAG 2.2) | Contraste suficiente, rótulo em todos os campos, navegação completa por teclado, foco visível, modais fecham com `Esc` e mantêm o foco no interior, resumo de erros focado com ligação a cada campo inválido, avisos anunciados a leitores de ecrã (`aria-live`). | Testes manuais no navegador (README) e inspecção do HTML gerado |
| RNF02 | Responsividade | Utilizável em computador e telemóvel: barra lateral passa a menu (☰) em ecrãs pequenos; tabelas deslizam horizontalmente. | Testes manuais no navegador; verificação em telemóvel físico por realizar |
| RNF03 | Usabilidade (heurísticas de Nielsen) | Mensagens de erro que explicam como corrigir; linguagem consistente; prevenção de erros (confirmações, bloqueios de eliminação); reconhecimento em vez de memorização (listas fixas, filtros visíveis). | Revisão da interface e dos textos |
| RNF04 | Segurança | Todo o conteúdo introduzido pelo utilizador é escapado antes de ser renderizado (protecção XSS). | Verificação automática em `tests/frontend-smoke.js` |
| RNF05 | Privacidade | Apenas dados fictícios (Lei n.º 22/11); nenhuma recolha de dados reais. | Revisão dos dados de `seed.js` e do manual |
| RNF06 | Portabilidade | Aplicação estática (HTML, CSS, JavaScript) sem passos de instalação nem compilação; abre por duplo clique ou por servidor local simples. | Instruções do README testadas |
| RNF07 | Desempenho | Dados locais; operações de leitura e gravação imediatas, sem pedidos de rede. | Observação directa |
| RNF08 | Manutenção e testes | Código organizado em módulos (IIFE) por responsabilidade; 38 verificações automáticas (`tests/frontend-smoke.js`). | `node tests/frontend-smoke.js` |

## 5. Rastreabilidade

| Módulo | PB / issue | Ficheiros principais | Sprint |
| --- | --- | --- | --- |
| Acesso e perfis | PB01, PB02 | `js/auth.js`, `js/views/login.js` | 1 |
| Dados e persistência | — | `js/seed.js`, `js/store.js` | 1–2 |
| Interface base (navegação, modais, validação) | — | `js/app.js`, `js/ui.js`, `css/styles.css` | 1–3 |
| Painel | — | `js/views/dashboard.js` | 2 |
| Turmas | PB03 | `js/views/turmas.js` | 2 |
| Alunos | PB04 | `js/views/alunos.js` | 2 |
| Ocorrências | PB05, PB06, PB09 | `js/views/ocorrencias.js` | 3 |
| Medidas | PB07, PB10 | `js/views/medidas.js` | 4 |
| Histórico | PB08 | `js/views/historico.js` | 4 |

## 6. Limitações e evolução prevista

- Não existe ainda **backend nem base de dados**: os dados residem no `localStorage` do navegador e as palavras-passe de demonstração estão em texto simples (aceitável apenas por serem fictícias). O modelo da secção [modelo-de-dados.md](modelo-de-dados.md) foi desenhado para migrar 1:1 para uma base de dados relacional; o protótipo Java da Sprint 1 (`sprint1-historias/`) já guarda palavras-passe com sal e hash (PBKDF2).
- A verificação em telemóvel físico e com leitor de ecrã ficou por realizar.
- A publicação online é opcional e está prevista na Sprint 5.
