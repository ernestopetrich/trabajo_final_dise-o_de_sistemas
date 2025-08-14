document.addEventListener('DOMContentLoaded', function() {

    verBodegasDesactualizadas();

});

function verBodegasDesactualizadas() {
    const $tabla = document.getElementById('tablaBodegasDesactualizadas');
    const $botonConfirmarBodegas = document.getElementById('botonConfirmarSeleccionBodegas');
    const $divTabla = document.getElementById("divTabla");
    const $divNoBodega = document.getElementById("noBodegas");

    fetch('http://localhost:8080/pantalla/mostrarBodegasParaActualizar')
        .then(res => res.json())
        .then(data => {
            if (data.length > 0) {
                $tabla.innerHTML = '';
                data.forEach(e => {
                    const row = `<tr>
                        <td>${e}</td>
                        <td><input type="checkbox" class="checkbox" value="${e}"> Seleccionar</td>
                    </tr>`;
                    $tabla.innerHTML += row;
                });
                $divTabla.style.display = 'block';
                $divNoBodega.style.display = 'none';
                $botonConfirmarBodegas.style.display = 'block';
                $botonConfirmarBodegas.disabled = false;
            } else {
                $divTabla.style.display = 'none';
                $divNoBodega.style.display = 'block';
            }
        })
        .catch(error => console.error('Error al recuperar bodegas:', error));
}


async function confirmarSeleccion() {
    console.log('confirmarSeleccion called'); // Log para verificar

    const checkboxes = document.querySelectorAll('.checkbox');
    const bodegasSeleccionadas = [];

    checkboxes.forEach(checkbox => {
        if (checkbox.checked) {
            bodegasSeleccionadas.push(checkbox.value);
        }
    });

    // Enviar las bodegas seleccionadas al servidor
    try {
        const response = await fetch('http://localhost:8080/pantalla/tomarSeleccionBodega', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(bodegasSeleccionadas) // Enviar como un array JSON
        });

        if (response.ok) {
            console.log('Bodegas seleccionadas enviadas al servidor');
        } else {
            console.error('Error al enviar bodegas al servidor');
        }
    } catch (error) {
        console.error('Error en la solicitud de actualización', error);
    }

    setTimeout(function() {
        window.location.href = 'http://localhost:8080/pantalla/pantallaResumenVinos';
    }, 500);

    Notification.requestPermission().then(perm => {
        if (perm === "granted") {
            new Notification('Actualización', { body: 'Se realizó una actualización de bodegas' });
        }
    });
}
