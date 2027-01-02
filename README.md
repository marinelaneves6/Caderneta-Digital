# Caderneta Digital do Coordenador de Turno

## Descrição
Aplicação destinada à gestão de ocorrências escolares,
alunos, turmas e medidas aplicadas pelo coordenador de turno.

## Objetivo
Digitalizar e facilitar o registo e acompanhamento
das ocorrências escolares.

## Funcionalidades principais
- Autenticação de utilizadores.
- Gestão de turmas.
- Gestão de alunos.
- Registo de ocorrências.
- Registo de medidas aplicadas.
- Consulta do histórico dos alunos.

## Equipa e documentação do processo

| Membro | Responsabilidade | Nome |
| --- | --- | --- |
| Membro 1 | Product Owner | Antonio Lucas |
| Membro 2 | Scrum Master | Marinela Neves |
| Membro 3 | Developer — Interface e Experiência | André Muinga |
| Membro 4 | Developer — Lógica e Dados | Patrick Franco |

- [processo.md](processo.md) — acordo de trabalho do grupo (resultados da Parte I do laboratório e regras do processo).
- Documentação de apoio: [Requisitos](docs/requisitos.md) · [Casos de uso](docs/casos-de-uso.md) · [Modelo de dados](docs/modelo-de-dados.md)
- Registo das sprints: [Sprint 1](sprints/sprint-1.md) · [Sprint 2](sprints/sprint-2.md) · [Sprint 3](sprints/sprint-3.md) · [Sprint 4](sprints/sprint-4.md) · [Sprint 5](sprints/sprint-5.md)
- Quadro Kanban (GitHub Projects): [Caderneta-Digital](https://github.com/users/marinelaneves6/projects/4) — colunas *Product Backlog*, *A fazer*, *Em curso*, *Em revisão* e *Concluído*; vistas «Sprint actual» e «Lista do produto»

## Como executar (frontend)

O frontend é uma aplicação web estática (HTML, CSS e JavaScript), sem passos de instalação nem de compilação.

1. Abra `src/frontend/index.html` diretamente no navegador (duplo clique), **ou**
2. Sirva a pasta localmente (recomendado):
   ```bash
   cd src/frontend
   python -m http.server 8000
   ```
   e abra `http://localhost:8000` no navegador.

Os dados são fictícios (Lei n.º 22/11) e ficam guardados no `localStorage` do navegador. Para repor os dados de demonstração, use o botão **Repor dados de demonstração** no ecrã de início de sessão.

### Contas de demonstração
| Perfil | E-mail | Palavra-passe | Permissões |
| --- | --- | --- | --- |
| Coordenador de Turno | `coordenador@escola.ao` | `coord123` | Turmas, alunos, ocorrências (criar/editar/eliminar) e medidas |
| Professor | `professor@escola.ao` | `prof123` | Ocorrências (criar/editar); restantes módulos só de consulta |
| Direção | `direcao@escola.ao` | `direcao123` | Apenas consulta |

### Estrutura do frontend
```
src/frontend/
├── index.html          Página base (carrega CSS e scripts)
├── css/styles.css      Estilos (layout responsivo, componentes, acessibilidade)
└── js/
    ├── seed.js         Dados fictícios iniciais
    ├── store.js        Persistência local (localStorage)
    ├── auth.js         Sessão e permissões por perfil
    ├── ui.js           Componentes de interface (modais, toasts, validação)
    ├── app.js          Encaminhamento (hash) e estrutura da aplicação
    └── views/          Ecrãs: login, painel, turmas, alunos, ocorrências,
                        medidas e histórico

Repositório: <https://github.com/marinelaneves6/Caderneta-Digital>

Outras pastas do repositório: `tests/` (testes automáticos), `sprints/` (registo das sprints), `sprint1-historias/` (aplicação em consola em Java: base comum da issue #21 e histórias PB02 e PB03 da Sprint 1 — ver [sprint1-historias/README.md](sprint1-historias/README.md)).

## Como executar (aplicação Java)

A pasta `sprint1-historias/` contém a aplicação em consola em Java: a base dos módulos (menu que descobre as páginas automaticamente, validações comuns e gravação em CSV por história) e as histórias PB02 e PB03. A partir dessa pasta:

```bash
./compilar.sh
java -cp modulos Main
```

Instruções completas (testes e como acrescentar uma página nova): [sprint1-historias/README.md](sprint1-historias/README.md).

## Manual de utilizador

### 1. Iniciar e terminar sessão
1. Abra a aplicação: é apresentado o ecrã **Iniciar sessão**.
2. Introduza o e-mail e a palavra-passe. Na caixa **Contas de demonstração**, o botão **Usar** preenche automaticamente as credenciais; o botão **Mostrar/Ocultar** alterna a visibilidade da palavra-passe.
3. Prima **Entrar**. Em caso de erro, é mostrada uma mensagem que explica o que verificar.
4. Para sair, use **Terminar sessão** no fundo da barra lateral.
5. **Repor dados de demonstração** (no ecrã de login) repõe os dados fictícios originais.

Cada perfil vê apenas as ações que lhe são permitidas: o **Coordenador de Turno** gere turmas, alunos, ocorrências e medidas; o **Professor** cria e edita ocorrências; a **Direção** apenas consulta.

### 2. Painel
Após o login é apresentado o painel com os indicadores (ocorrências por resolver, medidas em acompanhamento, alunos e turmas), as últimas ocorrências, as medidas a acompanhar e um gráfico de ocorrências por tipo. Os cartões de indicadores abrem o módulo correspondente.

### 3. Turmas
- **Consultar:** a lista mostra nome, curso, classe, turno, sala, número de alunos e ações.
- **Criar/editar** (Coordenador): botão **Nova turma** ou ícone de edição. Campos obrigatórios: nome (mínimo 3 caracteres, sem duplicados), curso, classe, turno e ano letivo no formato `AAAA/AAAA`; a sala é opcional.
- **Eliminar** (Coordenador): pede confirmação; é bloqueado se a turma tiver alunos associados (é indicado quantos).

### 4. Alunos
- **Consultar/filtrar:** pesquisa por nome, número ou encarregado e filtro por turma. O ícone de olho abre o **Histórico** do aluno.
- **Criar/editar** (Coordenador):
  - *Dados do aluno:* nome completo (mínimo 3 caracteres), número, turma e data de nascimento (não pode estar no futuro).
  - *Encarregado de educação:* nome, parentesco, telefone (9 dígitos) e e-mail (opcional, mas válido se preenchido).
- **Eliminar** (Coordenador): pede confirmação; é bloqueado se o aluno tiver ocorrências ou medidas, para preservar o histórico.

### 5. Ocorrências
- **Consultar/filtrar:** pesquisa e filtros por estado, gravidade e tipo.
- **Registar** (Coordenador e Professor): botão **Nova ocorrência**. Campos: assunto, tipo, gravidade, estado, data (não pode estar no futuro), hora, local, descrição (mínimo 10 caracteres), testemunhas e intervenientes (opcionais). Na secção **Alunos envolvidos** é possível associar vários alunos à mesma ocorrência, filtrando por turma ou nome; o contador indica quantos estão selecionados.
- **Detalhe:** apresenta os dados, a descrição, os alunos envolvidos (com ligação ao histórico), as testemunhas/intervenientes e as medidas associadas.
- **Editar:** disponível para Coordenador e Professor.
- **Eliminar** (Coordenador): pede confirmação e avisa que as medidas associadas também são eliminadas.
- **Registar medida** (Coordenador): a partir do detalhe da ocorrência, com a ocorrência e os alunos já pré-selecionados.

### 6. Medidas
- **Consultar/filtrar:** pesquisa e filtros por estado e tipo.
- **Registar/editar** (Coordenador): ocorrência, alunos abrangidos (pelo menos um, escolhidos entre os alunos da ocorrência), tipo, estado, data de aplicação, prazo (igual ou posterior à data), responsável e descrição (mínimo 5 caracteres). Ao marcar como **Cumprida** é registada automaticamente a data de cumprimento.
- **Atualizar estado** (Coordenador): a lista permite alterar o estado diretamente na tabela.
- **Eliminar** (Coordenador): pede confirmação.

### 7. Histórico do aluno
- Em **Histórico** escolha o aluno (agrupado por turma) e prima **Consultar histórico**; em alternativa, use o ícone de olho na lista de alunos.
- São apresentados os dados do aluno e do encarregado, os contadores de ocorrências e medidas e uma **linha do tempo** com ocorrências e medidas, da mais recente para a mais antiga, com ligação para cada ocorrência. O seletor **Trocar de aluno** permite mudar rapidamente.

### 8. Telemóvel e acessibilidade
Em ecrãs pequenos a barra lateral passa a um menu (☰) e as tabelas deslizam horizontalmente. Todos os campos têm rótulo; os erros são listados num resumo focado automaticamente, com ligação para cada campo inválido; os modais fecham com `Esc` e mantêm o foco no seu interior; os avisos são anunciados a leitores de ecrã (`aria-live`). A navegação completa pode ser feita por teclado.

## Relatório de testes

**Âmbito:** frontend (src/frontend). **Dados:** exclusivamente fictícios (Lei n.º 22/11).

### Testes automatizados
Script: `tests/frontend-smoke.js` — carrega os scripts do frontend num contexto isolado com `localStorage` simulado. Execução (requer Node.js; não é necessário para usar a aplicação):

```bash
node tests/frontend-smoke.js
```

Resultado: **38 verificações, todas aprovadas**.
- Autenticação e permissões: credenciais erradas recusadas; permissões de coordenador, professor e direção.
- Dados iniciais: 4 turmas, 14 alunos, 6 ocorrências, 6 medidas.
- CRUD e relações: criar/atualizar/eliminar turma; criar ocorrência associada a aluno; medidas por ocorrência e ocorrências por aluno.
- Renderização dos 12 ecrãs (login, painel, turmas, alunos, ocorrências, formulário novo/editar, detalhe válido/inexistente, medidas, histórico) sem erros nem conteúdo indefinido.
- Permissões refletidas na interface: direção sem botões de gestão e bloqueada no formulário de ocorrência; professor sem gestão de turmas/alunos/medidas mas com formulário de ocorrência; coordenador com gestão completa.
- Segurança: conteúdo HTML introduzido nos dados é escapado (proteção XSS).
- Reposição dos dados de demonstração.

### Testes manuais no navegador
| Cenário | Resultado |
| --- | --- |
| Login com coordenador, painel e navegação pelos 6 módulos | OK — indicadores, listas e detalhes corretos; sem erros na consola |
| Formulário de nova ocorrência submetido vazio | OK — resumo de erros focado, 6 erros e 6 campos com `aria-invalid` |
| Nova ocorrência com filtro de alunos por turma e aluno selecionado | OK — criada e aberto o detalhe com o aluno associado |
| Registo de medida a partir do detalhe (vazio e válido) | OK — modal com foco preso, erros explicativos, criação e atualização da lista |
| Modal de nova turma (vazio, válido, eliminar, bloquear com alunos) | OK — 4 erros, criação, confirmação de eliminação e bloqueio |
| Modal de novo aluno (vazio, válido, eliminar, bloquear com histórico) | OK — 7 erros, criação, eliminação e bloqueio |
| Perfil Direção | OK — sem botões de gestão; `#/ocorrencias/nova` mostra «Sem permissão» |
| Perfil Professor | OK — cria/edita ocorrências; sem gestão de turmas, alunos, medidas nem eliminação |
| Terminar sessão | OK — regressa ao ecrã de login |

### Limitações
Os dados residem apenas no `localStorage` do navegador (não existe ainda backend). A verificação em telemóvel físico e com leitor de ecrã ficou por realizar.