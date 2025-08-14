package demo.Modelo;

import demo.VinosAPI;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;


@Entity
@Table(name = "bodegas")
public class Bodega {
    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Getter
    @Setter
    private String coordenadas;
    @Getter
    @Setter
    private String descripcion;
    @Getter
    @Setter
    private String fechaUltimaActualizacion;

    @Getter
    @Setter
    private String historia;
    @Getter
    @Setter
    private String nombre;
    @Getter
    @Setter
    private int periodoActualizacion;

    @Getter
    @Setter
    @OneToMany(mappedBy = "bodega", fetch = FetchType.EAGER)
    private Set<Vino> vinos;


    public void actualizarDatosVino(VinosAPI v){
        this.vinos.forEach(vino -> {
            if(vino.sosVinoParaActualizar(v.getNombre())){
                vino.setPrecioArs(v.getPrecioArs());
                vino.setNotaDeCata(v.getNotaDeCata());
                vino.setImagenEtiqueta(v.getImagenEtiqueta());
            }

        });


    }

    public void setFechaUltimaActualizacion(LocalDateTime fecha){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.fechaUltimaActualizacion = fecha.format(formatter);
    }

    public Boolean tenesEsteVino(String nomVino){
        for (Vino vino : this.vinos){
            if (vino.sosEsteVino(nomVino)){
                return true;
            }
        }
        return false;
    }

    public void addVino(Vino vino){
        this.vinos.add(vino);
        vino.addBodega(this);
    }



    public Bodega() {
    }

    public Bodega(String coordenadas, String descripcion, String fechaUltimaActualizacion, String historia, String nombre, int periodoActualizacion, Set<Vino> vinos) {
        this.coordenadas = coordenadas;
        this.descripcion = descripcion;
        this.fechaUltimaActualizacion = fechaUltimaActualizacion;
        this.historia = historia;
        this.nombre = nombre;
        this.periodoActualizacion = periodoActualizacion;
        this.vinos = vinos;

        this.vinos.forEach(v -> {
            v.addBodega(this);
        });

    }

    @Override
    public String toString() {
        return "Bodega{" +
                "id=" + id +
                ", coordenadas='" + coordenadas + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", fechaUltimaActualizacion='" + fechaUltimaActualizacion + '\'' +
                ", historia='" + historia + '\'' +
                ", nombre='" + nombre + '\'' +
                ", periodoActualizacion=" + periodoActualizacion +
                ", vinos=" + vinos +
                '}';
    }



    public boolean estaParaActualizarNovedadesVino(LocalDateTime fechaHoraActual){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime fechaUltimaActualizacion = LocalDateTime
                .parse(getFechaUltimaActualizacion(), formatter)
                .plusDays(periodoActualizacion);
        return fechaHoraActual.isAfter(fechaUltimaActualizacion);
    }
}
