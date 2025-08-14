document.addEventListener('DOMContentLoaded', function(){
    verBodegasActualizadas()
})

function verBodegasActualizadas() {
    const $tabla = document.getElementById('tablaBodegasActualizadas')

    fetch('http://localhost:3001/bodegas/actualizadas').then(res=>{return res.json()}).then(data=>{
        $tabla.innerHTML = ''
        data.forEach(e => {
            const row = `<tr>
                <td>${e.nombre}</td>
                <td><a href="${e.cordenadasUbicacion}" target="_blank" rel="noopener noreferrer">Ubicacion</a></td>
                <td><a href="${e.historia}" target="_blank" rel="noopener noreferrer">Historia</a></td>
                <td>${e.periodoActualizacion}</td>
                <td>${e.fechaUltimaActualizacion}</td>
            </tr>`
            $tabla.innerHTML += row
        })
    })
}