package demo.Modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tipos_uva")
public class TipoUva {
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
    private String nombre;

    @Getter
    @Setter
    @OneToMany(mappedBy = "tipoUva", fetch = FetchType.EAGER)
    @JsonIgnore
    private Set<Varietal> varietales;

    public Boolean sosTipoUva(String nombre){
        return this.nombre.equals(nombre);
    }

    public TipoUva(String descripcion, String nombre) {
        this.descripcion = descripcion;
        this.nombre = nombre;
        varietales = new HashSet<>();
    }

    public TipoUva() {
    }

    protected void addVarietal(Varietal varietal){
        this.varietales.add(varietal);
    }

    @Override
    public String toString() {
        return "TipoUva{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}

