document.addEventListener('DOMContentLoaded', function(){
    verResumenVinosActualizados()
});

function verResumenVinosActualizados(){
    const $tabla = document.getElementById("tablaResumen");

    fetch('http://localhost:8080/pantalla/mostrarResumenVinosImportados').then(res => res.json()).then(data => {
        $tabla.innerHTML = '';
        console.log(data);
        data.forEach(e => {
            const row = `<tr>
                <td>${e.nomBodega}</td>
                <td>${e.nombre}</td>
                <td>${e.precioArs}</td>
                <td>${e.notaDeCata}</td>
            </tr>`;
            $tabla.innerHTML += row;
        });
    })
    .catch(error => console.error('Error al recuperar bodegas:', error));
}
