package demo.Modelo;

import demo.Observador.IObserverNotificacionActualizacion;

import java.time.LocalDateTime;

public class InterfazNotificacionPush implements IObserverNotificacionActualizacion {

    @Override
    public void notificarNovedadVinoParaBodega(String nombreUsuario, String nombreBodega, String nombreVino, LocalDateTime fecha) {
        System.out.println("Novedad: " + nombreUsuario + " - " + nombreBodega + " - " + nombreVino + " - " + fecha);
    }

}
