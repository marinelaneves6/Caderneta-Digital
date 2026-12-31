(function () {
  'use strict';

  function byDateDesc(a, b) {
    return (b.data + (b.hora || '')).localeCompare(a.data + (a.hora || ''));
  }

  function nomeAlunos(ids, alunoById) {
    return (ids || []).map(function (id) {
      return alunoById[id] ? alunoById[id].nome : 'Aluno removido';
    });
  }

  window.Views = window.Views || {};

  /* ===================== LISTA DE OCORRÊNCIAS ===================== */

  window.Views.ocorrencias = {
    render: function () {
      const esc = UI.esc;
      const m = Store.meta();
      const ocorrencias = Store.list('ocorrencias').sort(byDateDesc);
      const alunos = Store.list('alunos');
      const canCreate = Auth.can('ocorrencias:create');
      const canEdit = Auth.can('ocorrencias:edit');

      const alunoById = {};
      alunos.forEach(function (a) { alunoById[a.id] = a; });

      const rows = ocorrencias.map(function (o) {
        const nomes = nomeAlunos(o.alunos, alunoById);
        const search = [o.assunto, o.descricao, o.tipo, o.local, nomes.join(' ')].join(' ').toLowerCase();
        return (
          '<tr data-row data-estado="' + esc(o.estado) + '" data-gravidade="' + esc(o.gravidade) + '" data-tipo="' + esc(o.tipo) + '" data-search="' + esc(search) + '">' +
          '<td><strong>' + UI.formatDate(o.data) + '</strong><div class="muted small">' + esc(o.hora) + '</div></td>' +
          '<td><a class="list-title" href="#/ocorrencias/' + esc(o.id) + '">' + esc(o.assunto) + '</a>' +
          '<div class="muted small">' + esc(o.tipo) + ' · ' + esc(o.local) + '</div></td>' +
          '<td>' + esc(nomes.join(', ')) + '</td>' +
          '<td>' + UI.gravidadeBadge(o.gravidade) + '</td>' +
          '<td>' + UI.estadoOcorrenciaBadge(o.estado) + '</td>' +
          '<td class="cell-actions">' +
          '<a class="icon-btn" href="#/ocorrencias/' + esc(o.id) + '" aria-label="Ver ocorrência: ' + esc(o.assunto) + '" title="Ver detalhes">' + UI.icon('eye') + '</a>' +
          (canEdit
            ? '<a class="icon-btn" href="#/ocorrencias/' + esc(o.id) + '/editar" aria-label="Editar ocorrência: ' + esc(o.assunto) + '" title="Editar">' + UI.icon('edit') + '</a>'
            : '') +
          '</td>' +
          '</tr>'
        );
      }).join('');

      const table = ocorrencias.length
        ? '<div class="table-wrap"><table class="table">' +
          '<thead><tr><th>Data</th><th>Ocorrência</th><th>Alunos envolvidos</th><th>Gravidade</th><th>Estado</th><th>Ações</th></tr></thead>' +
          '<tbody>' + rows +
          '<tr id="no-results" hidden><td colspan="6" class="empty-cell">Nenhuma ocorrência corresponde aos filtros escolhidos.</td></tr>' +
          '</tbody></table></div>'
        : UI.empty('Ainda não há ocorrências registadas.', canCreate ? 'Registe a primeira ocorrência com o botão «Registar ocorrência».' : '');

      return {
        title: 'Ocorrências',
        html:
          '<div class="page-head">' +
          '<div><h1>Ocorrências</h1><p>Registe e consulte as ocorrências escolares.</p></div>' +
          (canCreate
            ? '<div class="page-actions"><a class="btn btn--primary" href="#/ocorrencias/nova">' + UI.icon('plus') + ' Registar ocorrência</a></div>'
            : '') +
          '</div>' +
          (ocorrencias.length
            ? '<div class="card filters" role="search" aria-label="Filtrar ocorrências">' +
              '<div class="field field--grow">' +
              '<label for="oc-q">Procurar</label>' +
              '<input class="input" id="oc-q" type="search" placeholder="Assunto, aluno, local ou descrição">' +
              '</div>' +
              '<div class="field">' +
              '<label for="oc-estado">Estado</label>' +
              '<select class="select" id="oc-estado">' + UI.options(m.estadosOcorrencia, '', 'Todos os estados') + '</select>' +
              '</div>' +
              '<div class="field">' +
              '<label for="oc-gravidade">Gravidade</label>' +
              '<select class="select" id="oc-gravidade">' + UI.options(m.gravidades, '', 'Todas as gravidades') + '</select>' +
              '</div>' +
              '<div class="field">' +
              '<label for="oc-tipo">Tipo</label>' +
              '<select class="select" id="oc-tipo">' + UI.options(m.tiposOcorrencia, '', 'Todos os tipos') + '</select>' +
              '</div>' +
              '</div>'
            : '') +
          '<div class="card">' + table + '</div>'
      };
    },

    bind: function (root) {
      const qInput = root.querySelector('#oc-q');
      const estadoSel = root.querySelector('#oc-estado');
      const gravSel = root.querySelector('#oc-gravidade');
      const tipoSel = root.querySelector('#oc-tipo');
      if (!qInput) return;

      function applyFilters() {
        const q = (qInput.value || '').trim().toLowerCase();
        const estado = estadoSel.value;
        const grav = gravSel.value;
        const tipo = tipoSel.value;
        let visible = 0;
        root.querySelectorAll('tr[data-row]').forEach(function (tr) {
          const match =
            (!q || tr.dataset.search.indexOf(q) !== -1) &&
            (!estado || tr.dataset.estado === estado) &&
            (!grav || tr.dataset.gravidade === grav) &&
            (!tipo || tr.dataset.tipo === tipo);
          tr.hidden = !match;
          if (match) visible += 1;
        });
        const empty = root.querySelector('#no-results');
        if (empty) empty.hidden = visible !== 0;
      }

      qInput.addEventListener('input', applyFilters);
      estadoSel.addEventListener('change', applyFilters);
      gravSel.addEventListener('change', applyFilters);
      tipoSel.addEventListener('change', applyFilters);
    }
  };

  /* ===================== FORMULÁRIO (NOVA / EDITAR) ===================== */

  window.Views.ocorrenciaForm = {
    render: function (ctx) {
      const esc = UI.esc;
      const m = Store.meta();
      const isEdit = ctx.params.mode === 'editar';

      if (isEdit && !Auth.can('ocorrencias:edit')) {
        return {
          title: 'Sem permissão',
          html: UI.messagePage('Sem permissão', 'O seu perfil não tem autorização para editar ocorrências.', '#/ocorrencias', 'Voltar às ocorrências')
        };
      }
      if (!isEdit && !Auth.can('ocorrencias:create')) {
        return {
          title: 'Sem permissão',
          html: UI.messagePage('Sem permissão', 'O seu perfil não tem autorização para registar ocorrências.', '#/ocorrencias', 'Voltar às ocorrências')
        };
      }

      const existing = isEdit ? Store.get('ocorrencias', ctx.params.id) : null;
      if (isEdit && !existing) {
        return {
          title: 'Ocorrência não encontrada',
          html: UI.messagePage('Ocorrência não encontrada', 'A ocorrência que pretende editar já não existe.', '#/ocorrencias', 'Voltar às ocorrências')
        };
      }

      const oc = existing || {
        assunto: '', tipo: '', gravidade: '', estado: 'Aberta',
        data: UI.todayISO(), hora: UI.nowTime(), local: '',
        descricao: '', alunos: [], testemunhas: '', intervenientes: ''
      };

      const turmas = Store.list('turmas');
      const alunos = Store.list('alunos');

      const turmaFilterOptions = turmas.map(function (t) {
        return { value: t.id, label: t.nome + ' · ' + t.turno };
      });

      const groups = turmas.map(function (t) {
        const list = alunos.filter(function (a) { return a.turmaId === t.id; });
        if (!list.length) return '';
        return (
          '<div class="student-group" data-group-turma="' + esc(t.id) + '">' +
          '<div class="student-group-title">' + esc(t.nome) + ' · ' + esc(t.turno) + '</div>' +
          list.map(function (a) {
            const checked = (oc.alunos || []).indexOf(a.id) !== -1 ? ' checked' : '';
            return (
              '<label class="student-row" data-search="' + esc((a.nome + ' ' + a.numero).toLowerCase()) + '">' +
              '<input type="checkbox" name="alunos" value="' + esc(a.id) + '" id="cb-' + esc(a.id) + '"' + checked + '>' +
              '<span class="st-num">' + esc(a.numero) + '</span>' +
              '<span>' + esc(a.nome) + '</span>' +
              '</label>'
            );
          }).join('') +
          '</div>'
        );
      }).join('');

      const backHref = isEdit ? '#/ocorrencias/' + encodeURIComponent(existing.id) : '#/ocorrencias';
      const backLabel = isEdit ? 'Voltar à ocorrência' : 'Voltar às ocorrências';
      const selectedCount = (oc.alunos || []).length;

      return {
        title: isEdit ? 'Editar ocorrência' : 'Nova ocorrência',
        html:
          '<a class="back-link" href="' + backHref + '">' + UI.icon('arrowLeft', 18) + ' ' + backLabel + '</a>' +
          '<div class="page-head">' +
          '<div><h1>' + (isEdit ? 'Editar ocorrência' : 'Registar ocorrência') + '</h1>' +
          '<p>Os campos assinalados com * são obrigatórios.</p></div>' +
          '</div>' +
          '<form id="oc-form" class="card form-card" novalidate>' +
          '<div class="error-summary" role="alert" tabindex="-1" hidden></div>' +

          '<div class="form-section">' +
          '<h2>Identificação</h2>' +
          '<div class="field">' +
          '<label for="f-assunto">Assunto *</label>' +
          '<input class="input" id="f-assunto" name="assunto" value="' + esc(oc.assunto) + '" placeholder="Ex.: Discussão entre alunos no intervalo" aria-describedby="err-assunto">' +
          '<p class="field-error" id="err-assunto" hidden></p>' +
          '</div>' +
          '<div class="grid grid--3">' +
          '<div class="field">' +
          '<label for="f-tipo">Tipo de ocorrência *</label>' +
          '<select class="select" id="f-tipo" name="tipo" aria-describedby="err-tipo">' + UI.options(m.tiposOcorrencia, oc.tipo, 'Selecione o tipo') + '</select>' +
          '<p class="field-error" id="err-tipo" hidden></p>' +
          '</div>' +
          '<div class="field">' +
          '<label for="f-gravidade">Gravidade *</label>' +
          '<select class="select" id="f-gravidade" name="gravidade" aria-describedby="err-gravidade">' + UI.options(m.gravidades, oc.gravidade, 'Selecione a gravidade') + '</select>' +
          '<p class="field-error" id="err-gravidade" hidden></p>' +
          '</div>' +
          '<div class="field">' +
          '<label for="f-estado">Estado *</label>' +
          '<select class="select" id="f-estado" name="estado">' + UI.options(m.estadosOcorrencia, oc.estado) + '</select>' +
          '</div>' +
          '</div>' +
          '<div class="grid grid--3">' +
          '<div class="field">' +
          '<label for="f-data">Data *</label>' +
          '<input class="input" id="f-data" name="data" type="date" value="' + esc(oc.data) + '" aria-describedby="err-data">' +
          '<p class="field-error" id="err-data" hidden></p>' +
          '</div>' +
          '<div class="field">' +
          '<label for="f-hora">Hora *</label>' +
          '<input class="input" id="f-hora" name="hora" type="time" value="' + esc(oc.hora) + '" aria-describedby="err-hora">' +
          '<p class="field-error" id="err-hora" hidden></p>' +
          '</div>' +
          '<div class="field">' +
          '<label for="f-local">Local *</label>' +
          '<select class="select" id="f-local" name="local" aria-describedby="err-local">' + UI.options(m.locais, oc.local, 'Selecione o local') + '</select>' +
          '<p class="field-error" id="err-local" hidden></p>' +
          '</div>' +
          '</div>' +
          '</div>' +

          '<div class="form-section">' +
          '<h2>Descrição dos acontecimentos</h2>' +
          '<div class="field">' +
          '<label for="f-descricao">O que aconteceu? *</label>' +
          '<textarea class="textarea" id="f-descricao" name="descricao" rows="4" aria-describedby="hint-descricao err-descricao">' + esc(oc.descricao) + '</textarea>' +
          '<p class="hint" id="hint-descricao">Descreva o sucedido com detalhe: contexto, intervenientes e consequências.</p>' +
          '<p class="field-error" id="err-descricao" hidden></p>' +
          '</div>' +
          '<div class="grid grid--2">' +
          '<div class="field">' +
          '<label for="f-testemunhas">Testemunhas <span class="muted">(opcional)</span></label>' +
          '<textarea class="textarea" id="f-testemunhas" name="testemunhas" rows="2" placeholder="Nome e qualidade de cada testemunha">' + esc(oc.testemunhas || '') + '</textarea>' +
          '</div>' +
          '<div class="field">' +
          '<label for="f-intervenientes">Intervenientes <span class="muted">(opcional)</span></label>' +
          '<textarea class="textarea" id="f-intervenientes" name="intervenientes" rows="2" placeholder="Quem interveio ou esteve envolvido">' + esc(oc.intervenientes || '') + '</textarea>' +
          '</div>' +
          '</div>' +
          '</div>' +

          '<div class="form-section">' +
          '<h2>Alunos envolvidos</h2>' +
          '<fieldset class="field" id="f-alunos" tabindex="-1" aria-describedby="hint-alunos err-alunos">' +
          '<legend class="sr-only">Alunos envolvidos</legend>' +
          '<p class="hint" id="hint-alunos">Selecione um ou mais alunos. Pode filtrar por turma ou procurar pelo nome.</p>' +
          '<div class="grid grid--2 student-filters">' +
          '<div class="field">' +
          '<label for="filtro-turma-alunos">Filtrar por turma</label>' +
          '<select class="select" id="filtro-turma-alunos">' + UI.options(turmaFilterOptions, '', 'Todas as turmas') + '</select>' +
          '</div>' +
          '<div class="field">' +
          '<label for="filtro-nome-alunos">Procurar aluno</label>' +
          '<input class="input" id="filtro-nome-alunos" type="search" placeholder="Nome ou número">' +
          '</div>' +
          '</div>' +
          '<div class="students-box" id="alunos-box">' +
          (groups || '<p class="muted small pad-sm">Ainda não há alunos registados. Registe primeiro um aluno.</p>') +
          '</div>' +
          '<p class="selected-count" id="selected-count" aria-live="polite"></p>' +
          '<p class="field-error" id="err-alunos" hidden></p>' +
          '</fieldset>' +
          '</div>' +

          '<div class="form-actions">' +
          '<a class="btn btn--secondary" href="' + backHref + '">Cancelar</a>' +
          '<button type="submit" class="btn btn--primary">' + (isEdit ? 'Guardar alterações' : 'Registar ocorrência') + '</button>' +
          '</div>' +
          '</form>'
      };
    },

    bind: function (root, ctx) {
      const esc = UI.esc;
      const isEdit = ctx.params.mode === 'editar';
      const existing = isEdit ? Store.get('ocorrencias', ctx.params.id) : null;
      const form = root.querySelector('#oc-form');
      if (!form) return;

      const turmaFilter = form.querySelector('#filtro-turma-alunos');
      const nomeFilter = form.querySelector('#filtro-nome-alunos');
      const box = form.querySelector('#alunos-box');
      const counter = form.querySelector('#selected-count');

      function updateCount() {
        const n = form.querySelectorAll('input[name="alunos"]:checked').length;
        counter.textContent =
          n === 0 ? 'Nenhum aluno selecionado.' :
          n === 1 ? '1 aluno selecionado.' : n + ' alunos selecionados.';
      }

      function filterStudents() {
        const turmaId = turmaFilter.value;
        const q = (nomeFilter.value || '').trim().toLowerCase();
        box.querySelectorAll('.student-group').forEach(function (group) {
          let visibleInGroup = 0;
          const groupMatches = !turmaId || group.dataset.groupTurma === turmaId;
          group.querySelectorAll('.student-row').forEach(function (row) {
            const matches = groupMatches && (!q || row.dataset.search.indexOf(q) !== -1);
            row.hidden = !matches;
            if (matches) visibleInGroup += 1;
          });
          group.hidden = visibleInGroup === 0;
        });
      }

      turmaFilter.addEventListener('change', filterStudents);
      nomeFilter.addEventListener('input', filterStudents);
      box.addEventListener('change', function (ev) {
        if (ev.target && ev.target.name === 'alunos') updateCount();
      });
      updateCount();

      form.addEventListener('submit', function (ev) {
        ev.preventDefault();
        const data = UI.formData(form);
        const selected = Array.prototype.map.call(
          form.querySelectorAll('input[name="alunos"]:checked'),
          function (i) { return i.value; }
        );
        const errors = {};

        if (!data.assunto || data.assunto.length < 3) errors.assunto = 'Indique um assunto para a ocorrência (mínimo 3 caracteres).';
        if (!data.tipo) errors.tipo = 'Selecione o tipo de ocorrência.';
        if (!data.gravidade) errors.gravidade = 'Selecione a gravidade da ocorrência.';
        if (!data.data) {
          errors.data = 'Indique a data em que a ocorrência aconteceu.';
        } else if (data.data > UI.todayISO()) {
          errors.data = 'A data não pode ser posterior a hoje.';
        }
        if (!data.hora) errors.hora = 'Indique a hora aproximada da ocorrência.';
        if (!data.local) errors.local = 'Selecione o local onde a ocorrência aconteceu.';
        if (!data.descricao || data.descricao.length < 10) {
          errors.descricao = 'Descreva o que aconteceu (mínimo 10 caracteres).';
        }
        if (!selected.length) errors.alunos = 'Selecione pelo menos um aluno envolvido na ocorrência.';

        if (Object.keys(errors).length) {
          UI.formErrors(form, errors);
          return;
        }

        const user = Auth.user();
        const payload = {
          assunto: data.assunto,
          tipo: data.tipo,
          gravidade: data.gravidade,
          estado: data.estado,
          data: data.data,
          hora: data.hora,
          local: data.local,
          descricao: data.descricao,
          alunos: selected,
          testemunhas: data.testemunhas || '',
          intervenientes: data.intervenientes || ''
        };

        if (isEdit && existing) {
          Store.update('ocorrencias', existing.id, payload);
          UI.toast('Ocorrência atualizada com sucesso.');
          CadernetaApp.navigate('#/ocorrencias/' + existing.id);
        } else {
          payload.registadoPor = user ? user.id : '';
          payload.criadoEm = new Date().toISOString();
          const created = Store.add('ocorrencias', payload);
          UI.toast('Ocorrência registada com sucesso.');
          CadernetaApp.navigate('#/ocorrencias/' + created.id);
        }
      });
    }
  };

  /* ===================== DETALHE DA OCORRÊNCIA ===================== */

  window.Views.ocorrenciaDetalhe = {
    render: function (ctx) {
      const esc = UI.esc;
      const oc = Store.get('ocorrencias', ctx.params.id);
      if (!oc) {
        return {
          title: 'Ocorrência não encontrada',
          html: UI.messagePage('Ocorrência não encontrada', 'A ocorrência que procura não existe ou foi eliminada.', '#/ocorrencias', 'Voltar às ocorrências')
        };
      }

      const alunos = Store.list('alunos');
      const alunoById = {};
      alunos.forEach(function (a) { alunoById[a.id] = a; });
      const userById = {};
      Store.list('users').forEach(function (u) { userById[u.id] = u; });
      const medidas = Store.medidasDaOcorrencia(oc.id);
      const canEdit = Auth.can('ocorrencias:edit');
      const canDelete = Auth.can('ocorrencias:delete');
      const canCreateMedida = Auth.can('medidas:create');

      const alunosChips = (oc.alunos || []).map(function (id) {
        const a = alunoById[id];
        if (!a) return '';
        return '<a class="chip" href="#/historico/' + esc(a.id) + '">' + esc(a.nome) + '</a>';
      }).join('');

      const registadoPor = userById[oc.registadoPor] ? userById[oc.registadoPor].nome : '—';

      const medidasTable = medidas.length
        ? '<div class="table-wrap"><table class="table">' +
          '<thead><tr><th>Medida</th><th>Alunos</th><th>Prazo</th><th>Estado</th></tr></thead>' +
          '<tbody>' +
          medidas.map(function (med) {
            const nomes = (med.alunoIds || []).map(function (id) {
              return alunoById[id] ? alunoById[id].nome : 'Aluno removido';
            }).join(', ');
            return (
              '<tr>' +
              '<td><strong>' + esc(med.tipo) + '</strong><div class="muted small pre-line">' + esc(med.descricao) + '</div></td>' +
              '<td>' + esc(nomes) + '</td>' +
              '<td>' + UI.formatDate(med.prazo) + '</td>' +
              '<td>' + UI.estadoMedidaBadge(med.estado) + '</td>' +
              '</tr>'
            );
          }).join('') +
          '</tbody></table></div>'
        : UI.empty('Sem medidas registadas', 'Ainda não foi aplicada nenhuma medida a esta ocorrência.');

      return {
        title: oc.assunto,
        html:
          '<a class="back-link" href="#/ocorrencias">' + UI.icon('arrowLeft', 18) + ' Voltar às ocorrências</a>' +
          '<div class="page-head">' +
          '<div>' +
          '<h1>' + esc(oc.assunto) + '</h1>' +
          '<div class="badge-row">' +
          UI.estadoOcorrenciaBadge(oc.estado) +
          UI.gravidadeBadge(oc.gravidade) +
          '<span class="badge badge--neutral">' + esc(oc.tipo) + '</span>' +
          '</div>' +
          '</div>' +
          '<div class="page-actions">' +
          (canEdit
            ? '<a class="btn btn--secondary" href="#/ocorrencias/' + esc(oc.id) + '/editar">' + UI.icon('edit', 18) + ' Editar</a>'
            : '') +
          (canDelete
            ? '<button type="button" class="btn btn--danger-ghost" id="btn-eliminar-oc">' + UI.icon('trash', 18) + ' Eliminar</button>'
            : '') +
          '</div>' +
          '</div>' +

          '<section class="card form-card" aria-label="Detalhes da ocorrência" style="margin-bottom:20px;">' +
          '<div class="detail-grid">' +
          '<div><div class="meta-label">Data</div>' + UI.formatDateLong(oc.data) + '</div>' +
          '<div><div class="meta-label">Hora</div>' + esc(oc.hora) + '</div>' +
          '<div><div class="meta-label">Local</div>' + esc(oc.local) + '</div>' +
          '<div><div class="meta-label">Registado por</div>' + esc(registadoPor) + '</div>' + '<div><div class="meta-label">Data de registo</div>' + (oc.criadoEm ? new Date(oc.criadoEm).toLocaleDateString('pt-PT') : '-') + '</div>' +
          '</div>' +
          '<hr class="divider">' +
          '<h2 class="section-title">Descrição dos acontecimentos</h2>' +
          '<p class="pre-line">' + esc(oc.descricao) + '</p>' +
          '<h2 class="section-title">Alunos envolvidos</h2>' +
          '<div class="chips">' + (alunosChips || '<span class="muted">Nenhum aluno associado.</span>') + '</div>' +
          '<div class="grid grid--2" style="margin-top:18px;">' +
          '<div><h2 class="section-title">Testemunhas</h2>' +
          '<p class="pre-line">' + (esc(oc.testemunhas) || '<span class="muted">Não foram indicadas testemunhas.</span>') + '</p></div>' +
          '<div><h2 class="section-title">Intervenientes</h2>' +
          '<p class="pre-line">' + (esc(oc.intervenientes) || '<span class="muted">Não foram indicados intervenientes.</span>') + '</p></div>' +
          '</div>' +
          '</section>' +

          '<div class="page-head page-head--compact">' +
          '<div><h2 class="h2-section">Medidas aplicadas</h2><p class="muted">Medidas e decisões associadas a esta ocorrência.</p></div>' +
          (canCreateMedida
            ? '<div class="page-actions"><button type="button" class="btn btn--primary" id="btn-nova-medida">' + UI.icon('plus') + ' Registar medida</button></div>'
            : '') +
          '</div>' +
          '<div class="card">' + medidasTable + '</div>'
      };
    },

    bind: function (root, ctx) {
      const oc = Store.get('ocorrencias', ctx.params.id);
      if (!oc) return;

      const delBtn = root.querySelector('#btn-eliminar-oc');
      if (delBtn) {
        delBtn.addEventListener('click', async function () {
          const medidas = Store.medidasDaOcorrencia(oc.id);
          const extra = medidas.length
            ? ' Tem ' + medidas.length + (medidas.length === 1 ? ' medida associada' : ' medidas associadas') + ', que também serão eliminadas.'
            : '';
          const ok = await UI.confirm({
            title: 'Eliminar ocorrência',
            message: 'Tem a certeza de que pretende eliminar a ocorrência «' + oc.assunto + '»?' + extra + ' Esta ação não pode ser anulada.',
            confirmLabel: 'Eliminar ocorrência',
            danger: true
          });
          if (!ok) return;
          medidas.forEach(function (m) { Store.remove('medidas', m.id); });
          Store.remove('ocorrencias', oc.id);
          UI.toast('Ocorrência eliminada.');
          CadernetaApp.navigate('#/ocorrencias');
        });
      }

      const medBtn = root.querySelector('#btn-nova-medida');
      if (medBtn && window.CadernetaActions && window.CadernetaActions.openMedidaModal) {
        medBtn.addEventListener('click', function () {
          window.CadernetaActions.openMedidaModal({
            ocorrenciaId: oc.id,
            onSaved: function () { CadernetaApp.refresh(); }
          });
        });
      }
    }
  };
})();
