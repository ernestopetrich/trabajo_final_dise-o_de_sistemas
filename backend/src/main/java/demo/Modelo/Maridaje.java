package demo.Modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "maridajes")
public class Maridaje {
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
    @Column(name = "nombre_maridaje")
    private String nombre;

    @Getter
    @Setter
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_vino")
    @JsonIgnore
    private Vino vino;

    public Maridaje(String descripcion, String nombre) {
        this.descripcion = descripcion;
        this.nombre = nombre;
    }

    protected void addVino(Vino vino){
        this.vino = vino;
    }

    public Maridaje() {
    }

    public Boolean sosMaridaje(String nombre){
        return this.nombre.equals(nombre);
    }


    @Override
    public String toString() {
        return "Maridaje{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
