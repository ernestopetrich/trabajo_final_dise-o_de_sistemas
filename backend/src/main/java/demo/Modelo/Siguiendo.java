package demo.Modelo;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "siguiendo")
public class Siguiendo {
    @Getter @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Getter @Setter
    @Column
    private String fechaInicio;
    @Getter @Setter
    @Column
    private String fechaFin;

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_enofilo")
    private Enofilo enofilo;

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_bodega")
    private Bodega bodega;


    public Siguiendo(String fechaInicio, String fechaFin, Enofilo enofilo, Bodega bodega) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.enofilo = enofilo;
        this.bodega = bodega;
    }

    public Siguiendo() {

    }

    public boolean sosDeBodega(Bodega bodega) {
        return this.bodega.getNombre().equals(bodega.getNombre());
    }

    @Override
    public String toString() {
        return "Siguiendo{" +
                "id=" + id +
                ", fechaInicio='" + fechaInicio + '\'' +
                ", fechaFin='" + fechaFin + '\'' +
                ", enofilo=" + enofilo.getNombre() +
                ", bodega=" + bodega.getNombre() +
                '}';
    }
}
