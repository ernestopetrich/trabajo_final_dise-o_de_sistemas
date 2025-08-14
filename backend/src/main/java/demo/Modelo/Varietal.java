package demo.Modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "varietales")
public class Varietal {
    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Getter
    @Setter
    private String descripcion;
    @Getter
    @Setter
    @Column(name = "porcentaje_composicion")
    private int porcentajeComposicion;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "id_tipo_uva")
    private TipoUva tipoUva;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "id_vino")
    @JsonIgnore
    private Vino vino;

    public Varietal(String descripcion, int porcentajeComposicion, TipoUva tipoUva) {
        this.descripcion = descripcion;
        this.porcentajeComposicion = porcentajeComposicion;
        this.tipoUva = tipoUva;
        this.tipoUva.addVarietal(this);

    }

    public Varietal() {
    }

    protected void addVino(Vino vino){
        this.vino = vino;
    }

    @Override
    public String toString() {
        return "Varietal{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", porcentajeComposicion=" + porcentajeComposicion +
                ", tipoUva=" + tipoUva +
                '}';
    }
}
