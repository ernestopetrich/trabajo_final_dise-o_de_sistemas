package demo.Observador;

import java.time.LocalDateTime;

public interface IObserverNotificacionActualizacion {

    void notificarNovedadVinoParaBodega(String nombreUsuario,
                                               String nombreBodega,
                                               String nombreVino,
                                               LocalDateTime fecha);
}
