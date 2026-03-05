
// async function updatePerson(id) {
//     // console.log(id);
//
//     let response = await fetch(`/home/api/update/${id}`, {
//         method: 'PUT'
//     });
//     if (response.ok) {
//         console.log("обновлено")
//         console.log(await response.text());
//
//         // document.querySelector(`tr[data-id='${id}']`);
//     }
// }


async function deletePerson(id) {
    // console.log(id);

    let response = await fetch(`/home/api/delete/${id}`, {
        method: 'DELETE'
    });
    if (response.ok) {
        console.log("удалено")
        console.log(await response.text());

        document.querySelector(`tr[data-id='${id}']`).remove();
    }
}


let sortStates = {};
// let sortDirection=1;
// let isUp=true;

function sortTable(columnIndex) {
    console.log(columnIndex)

    if (sortStates[columnIndex] === undefined) {
        sortStates[columnIndex] = 'asc';
    }

    // if (isUp){
    //     sortDirection=-1;
    // }
    // else
    //     sortDirection=1;

    // isUp=!isUp;

    let body = document.getElementsByTagName('tbody')[0];
    let rows = Array.from(body.getElementsByTagName("tr"));
    let headers = document.getElementsByTagName("th");


    // console.log(rows[0])

    let sortedRows = rows.sort((rowA, rowB) => {
        let cellA = rowA.cells[columnIndex].innerText;
        let cellB = rowB.cells[columnIndex].innerText;

        let sortDirection = sortStates[columnIndex] === 'asc' ? 1 : -1;

        if (!isNaN(cellA) && !isNaN(cellB)) {
            return sortDirection * (Number(cellA) - Number(cellB));
        }
        return sortDirection * (cellA.localeCompare(cellB));
    })

    for (const header of headers) {
        let arr = header.innerText.split(' ');
        header.innerText = arr[0];


    }


    if (sortStates[columnIndex] === 'asc') {
        sortStates[columnIndex] = 'desc'
        headers[columnIndex].innerText = headers[columnIndex].innerText + ' ⬆️'
    } else {
        sortStates[columnIndex] = 'asc'
        headers[columnIndex].innerText = headers[columnIndex].innerText + ' ⬇️'

    }

    sortedRows.forEach(row => {
        body.appendChild(row)
    })
}

