package demo.Modelo;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "notificaciones")
public class Notificacion {
    @Getter@Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Getter@Setter
    private String nombreBodega;
    @Getter@Setter
    private String nombreVino;
    @Getter@Setter
    private String nombreUsuario;
    @Getter@Setter
    private LocalDateTime fecha;

    public Notificacion(String nombreBodega, String nombreVino, String nombreUsuario, LocalDateTime fecha) {
        this.nombreBodega = nombreBodega;
        this.nombreVino = nombreVino;
        this.nombreUsuario = nombreUsuario;
        this.fecha = fecha;
    }
}
