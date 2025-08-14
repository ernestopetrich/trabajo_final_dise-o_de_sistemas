package demo.Sujeto;

import demo.Observador.IObserverNotificacionActualizacion;

import java.util.ArrayList;
import java.util.List;

public interface ISujetoNotificacionActualizacion {

    List<IObserverNotificacionActualizacion> observadores = new ArrayList<>();
    
    void notificar();
    void suscribir(IObserverNotificacionActualizacion observer);
    void quitar(IObserverNotificacionActualizacion observer);
}
