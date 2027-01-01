const COLUMNS = [
    { title: 'Номер в базе',       width: '5%',  align: 'left'   },
    { title: 'Наименование формы', width: '22%', align: 'left'   },
    { title: 'Описание',           width: '38%', align: 'left'   },
    { title: 'Статус',             width: '15%', align: 'center' },
    { title: 'Автор',              width: '20%', align: 'left'   },
];

function renderHeader(table) {
    const thead = table.querySelector('thead tr');
    thead.innerHTML = '';
    COLUMNS.forEach(col => {
        const th = document.createElement('th');
        th.textContent = col.title;
        th.style.width = col.width;
        th.style.textAlign = col.align;
        thead.appendChild(th);
    });
}

async function loadTemplates() {
    const table = document.querySelector('.table-container table');
    const tbody = document.getElementById('templatesBody');

    table.style.tableLayout = 'fixed';
    renderHeader(table);
    tbody.innerHTML = '';

    try {
        const response = await fetch('/api/v1/report-templates', { method: 'GET' });

        if (response.status === 401 || response.status === 403) {
            window.location.href = '/login';
            return;
        }
        if (!response.ok) {
            throw new Error('HTTP ' + response.status);
        }

        const templates = await response.json();

        if (!templates.length) {
            tbody.appendChild(createMessageRow('Типов отчетов пока нет'));
            return;
        }

        templates.forEach(t => tbody.appendChild(createTemplateRow(t)));
    } catch (e) {
        console.error('Не удалось загрузить типы отчётов:', e);
        tbody.appendChild(createMessageRow('Ошибка загрузки данных'));
    }
}

function createTemplateRow(t) {
    const tr = document.createElement('tr');

    tr.appendChild(createCell(t.id, 0));
    tr.appendChild(createCell(t.title, 1));
    tr.appendChild(createCell(t.description, 2));

    tr.appendChild(createCell(t.isActive ? '🟢 активный' : '🔴 неактивный', 3));

    tr.appendChild(createCell(t.createdByName, 4));

    return tr;
}

function createCell(value, columnIndex) {
    const td = document.createElement('td');
    td.textContent = value;
    td.style.textAlign = COLUMNS[columnIndex].align;
    return td;
}

function createMessageRow(text) {
    const tr = document.createElement('tr');
    const td = document.createElement('td');
    td.colSpan = COLUMNS.length;
    td.textContent = text;
    td.style.textAlign = 'center';
    tr.appendChild(td);
    return tr;
}

document.addEventListener('DOMContentLoaded', loadTemplates);