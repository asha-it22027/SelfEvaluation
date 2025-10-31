async function loadEvaluations() {
    const res = await fetch('/api/evaluations');
    const data = await res.json();

    const tableBody = document.querySelector('#evaluationTable tbody');
    const filterDate = document.getElementById("filterDate").value;
    const userFilter = document.getElementById("userFilter").value;

    tableBody.innerHTML = "";

    const userSet = new Set();
    let top = { user: '', progress: 0 };
    let chartData = [];

    data.forEach(e => {
        const progress = Math.round((e.confidence + e.consistency + e.discipline + e.focus + e.time_management) / 5);
        userSet.add(e.user);

        if ((!filterDate || e.date === filterDate) &&
            (!userFilter || e.user === userFilter)) {

            tableBody.innerHTML += `
        <tr>
          <td>${e.id}</td>
          <td>${e.user}</td>
          <td>${e.confidence}</td>
          <td>${e.consistency}</td>
          <td>${e.discipline}</td>
          <td>${e.focus}</td>
          <td>${e.time_management}</td>
          <td>${progress}%</td>
          <td>${e.date}</td>
          <td>
            <button onclick="editEval(${e.id})">✏️</button>
            <button onclick="deleteEval(${e.id})">🗑️</button>
          </td>
        </tr>
      `;

            chartData.push({ user: e.user, progress });
            if (progress > top.progress) top = { user: e.user, progress };
        }
    });

    // Populate dropdown
    const userDropdown = document.getElementById("userFilter");
    userDropdown.innerHTML = '<option value="">All</option>';
    userSet.forEach(u => {
        userDropdown.innerHTML += `<option>${u}</option>`;
    });

    document.getElementById("topPerformer").innerText =
        `Top performer: ${top.user} with ${top.progress}%`;

    drawChart(chartData);
}

document.getElementById("evalForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const form = e.target;
    const formData = new FormData(form);
    const data = {};
    formData.forEach((v, k) => data[k] = v);
    data.progress = Math.round((+data.confidence + +data.consistency + +data.discipline + +data.focus + +data.time_management) / 5);

    const id = form.dataset.editId;
    const url = id ? `/api/evaluations/${id}` : '/api/evaluations';
    const method = id ? 'PUT' : 'POST';

    await fetch(url, {
        method,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    form.reset();
    delete form.dataset.editId;
    loadEvaluations();
});

async function deleteEval(id) {
    if (confirm("Delete this entry?")) {
        await fetch(`/api/evaluations/${id}`, { method: 'DELETE' });
        loadEvaluations();
    }
}

async function editEval(id) {
    const res = await fetch('/api/evaluations');
    const data = await res.json();
    const entry = data.find(e => e.id === id);
    const form = document.getElementById("evalForm");
    for (let key in entry) {
        if (form[key]) form[key].value = entry[key];
    }
    form.dataset.editId = id;
}

document.getElementById("filterDate").addEventListener("change", loadEvaluations);
document.getElementById("userFilter").addEventListener("change", loadEvaluations);
window.addEventListener("load", loadEvaluations);
