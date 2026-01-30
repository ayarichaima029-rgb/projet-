<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Smart Capteur</title>
  <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
  <style>
    body {
      margin: 0;
      font-family: Arial, sans-serif;
      background-color: #f4f4f4;
      display: flex;
      height: 100vh;
    }

    .left, .right {
      padding: 20px;
      box-sizing: border-box;
    }

    .left {
      width: 60%;
      background-color: #2c3e50; /* navy blue */
      color: white;
      overflow-y: auto;
    }

    .right {
      width: 40%;
      background-color: #ecf0f1; /* light grey/beige */
      color: #2c3e50;
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: center;
    }

    .oval-input {
      border-radius: 25px;
      border: 2px solid #2c3e50;
      padding: 10px 20px;
      margin: 10px;
      font-size: 16px;
      width: 200px;
      background: white;
      text-align: center;
    }

    button {
      background-color: #8b4513; /* dark brown */
      color: white;
      border: none;
      padding: 10px 20px;
      border-radius: 15px;
      font-size: 16px;
      margin-top: 20px;
      cursor: pointer;
    }

    table {
      width: 100%;
      margin-top: 20px;
      background: white;
      border-collapse: collapse;
    }

    th, td {
      padding: 10px;
      border: 1px solid #ccc;
      text-align: center;
    }

    canvas {
      margin-top: 20px;
    }
  </style>
</head>
<body>

<div class="left">
  <h2>Tableau des données</h2>
  <table id="dataTable">
    <thead>
      <tr>
        <th>Date</th>
        <th>Heure</th>
        <th>Température (°C)</th>
        <th>Humidité (%)</th>
      </tr>
    </thead>
    <tbody></tbody>
  </table>

  <canvas id="tempChart" width="500" height="200"></canvas>
  <canvas id="humiChart" width="500" height="200"></canvas>
</div>

<div class="right">
  <input type="number" id="tempInput" class="oval-input" placeholder="Température (°C)">
  <input type="number" id="humiInput" class="oval-input" placeholder="Humidité (%)">

  <div class="oval-input" id="dateBox">Date: --/--/----</div>
  <div class="oval-input" id="timeBox">Heure: --:--:--</div>

  <button id="startBtn">Démarrer</button>
</div>

<script>
  const tempInput = document.getElementById('tempInput');
  const humiInput = document.getElementById('humiInput');
  const dateBox = document.getElementById('dateBox');
  const timeBox = document.getElementById('timeBox');
  const tableBody = document.querySelector('#dataTable tbody');

  const tempValues = [];
  const humiValues = [];
  const labels = [];

  const tempChart = new Chart(document.getElementById('tempChart'), {
    type: 'line',
    data: {
      labels: labels,
      datasets: [{
        label: 'Température (°C)',
        data: tempValues,
        borderColor: 'orange',
        fill: false
      }]
    }
  });

  const humiChart = new Chart(document.getElementById('humiChart'), {
    type: 'line',
    data: {
      labels: labels,
      datasets: [{
        label: 'Humidité (%)',
        data: humiValues,
        borderColor: 'blue',
        fill: false
      }]
    }
  });

  function updateTime() {
    const now = new Date();
    dateBox.textContent = "Date: " + now.toLocaleDateString();
    timeBox.textContent = "Heure: " + now.toLocaleTimeString();
  }
  setInterval(updateTime, 1000);
  updateTime();

  document.getElementById('startBtn').addEventListener('click', () => {
    const temp = parseFloat(tempInput.value);
    const humi = parseFloat(humiInput.value);
    const now = new Date();
    const date = now.toLocaleDateString();
    const time = now.toLocaleTimeString();

    if (isNaN(temp) || isNaN(humi)) {
      alert("Saisissez des valeurs valides !");
      return;
    }

    const newRow = <tr><td>${date}</td><td>${time}</td><td>${temp}</td><td>${humi}</td></tr>;
    tableBody.insertAdjacentHTML('afterbegin', newRow);

    labels.push(time);
    tempValues.push(temp);
    humiValues.push(humi);

    if (labels.length > 10) {
      labels.shift();
      tempValues.shift();
      humiValues.shift();
    }

    tempChart.update();
    humiChart.update();
  });
</script>

</body>
</html>