document.addEventListener('DOMContentLoaded', function(){
    actualizarBodegas()
})

function actualizarBodegas() {
    const $tabla = document.getElementById('tablaVinos')

    fetch('http://localhost:3001/vinos/bodega?idBodega=1').then(res=>{return res.json()}).then(data=>{
        $tabla.innerHTML = ''
        data.forEach(e => {
            const row = `<tr>
            <td>${e.idBodega}</td>
            <td>${e.idVino}</td>
            <td>${e.precioARS}</td>
            <td>${e.notaDeCataBodega}</td>
            </tr>`
            $tabla.innerHTML += row
        })
    })
}