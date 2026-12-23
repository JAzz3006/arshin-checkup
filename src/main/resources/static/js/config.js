async function preProcessAll(){

    const result = document.getElementById("result-preprocess");
    const tableBody = document.getElementById("preprocess-summary-table-body");

    tableBody.innerHTML = "";
    result.textContent = "Ожидайте...";

    try{
        const response = await fetch(`/api/mi/preprocess/all`, {
        method: "POST"
        });

        const data = await response.json();

        if (!response.ok) {
            result.textContent = data.message ?? "Ответ содержит ошибку";
            return;
        }

        tableBody.innerHTML = "";
        const total = Object.values(data).reduce((sum, count) => sum + count, 0);
        result.textContent = `Обработано СИ: ${total}`;

        Object.entries(data).forEach(([status, count]) => {
            const row = document.createElement("tr");

            const statusCell = document.createElement("td");
            statusCell.textContent = status;
            row.appendChild(statusCell);

            const countCell = document.createElement("td");
            countCell.textContent = count;
            row.appendChild(countCell);

            tableBody.appendChild(row);
        });

    }catch(error){
        console.error(error);
        result.textContent = "Ошибка обращения к серверу";
    }
}

let loading = false;

async function loadFromXlsx(){
    if (loading) return

    loading = true;

    const result = document.getElementById("result-preprocess");
    const tableBody = document.getElementById("preprocess-summary-table-body");

    tableBody.innerHTML = "";
    result.textContent = "Ожидайте...";

    try{
        const response = await fetch(`/api/mi/fill-in-massive`, {
        method: "POST"
        });

        if(!response.ok){
             throw new Error(`HTTP ${response.status}`);
        }

        result.textContent = "База данных заполнена "

    }catch(error){
        console.error(error);
        result.textContent = "Ошибка обращения к серверу";
    }finally{
        loading = false;
    }
}

async function preProcessByPattern(){
    const result = document.getElementById("result-preprocess");
    const tableBody = document.getElementById("preprocess-summary-table-body");
    const pattern = document.getElementById("preprocess-pattern").value;

    if (!pattern.trim()) {
        result.textContent = "Введите шаблон модели СИ";
        return;
    }

    tableBody.innerHTML = "";
    result.textContent = "Ожидайте...";

    try{
        const response = await fetch(`/api/mi/preprocess/by-pattern?pattern=${encodeURIComponent(pattern)}`, {
            method: "POST"
        });

        const data = await response.json();

        if (!response.ok) {
            result.textContent = data.message ?? "Ответ содержит ошибку";
            return;
        }

        const total = Object.values(data).reduce((sum, count) => sum + count, 0);
        result.textContent = `Обработано СИ: ${total}`;

        Object.entries(data).forEach(([status, count]) => {
            const row = document.createElement("tr");

            const statusCell = document.createElement("td");
            statusCell.textContent = status;
            row.appendChild(statusCell);

            const countCell = document.createElement("td");
            countCell.textContent = count;
            row.appendChild(countCell);

            tableBody.appendChild(row);
        });

    }catch(error){
        console.error(error);
        result.textContent = "Ошибка обращения к серверу";
    }
}