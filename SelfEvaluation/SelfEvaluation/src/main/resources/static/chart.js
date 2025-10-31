let chart;

function drawChart(data) {
    const ctx = document.getElementById("progressChart").getContext("2d");
    const labels = data.map(d => d.user);
    const values = data.map(d => d.progress);

    if (chart) chart.destroy();

    chart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels,
            datasets: [{
                label: "Progress %",
                data: values,
                backgroundColor: "skyblue"
            }]
        },
        options: {
            scales: {
                y: { beginAtZero: true, max: 100 }
            }
        }
    });
}
