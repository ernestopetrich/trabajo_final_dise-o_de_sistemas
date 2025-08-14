package demo.Modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "vinos")
public class Vino {
    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vino")
    private int id;
    //private LocalDateTime fechaActualizacion;
    @Getter
    @Setter
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_bodega")
    @JsonIgnore
    private Bodega bodega;

    @Getter
    @Setter
    private String nombre;
    @Getter
    @Setter
    private String imagenEtiqueta;
    @Getter
    @Setter
    private int notaDeCata;
    @Getter
    @Setter
    private double precioArs;
    @Getter
    @Setter
    private String añada;

    @Getter
    @Setter
    @OneToMany(mappedBy = "vino", fetch = FetchType.EAGER)
    private Set<Maridaje> maridajes;

    @Getter
    @Setter
    @OneToMany(mappedBy = "vino", fetch = FetchType.EAGER)
    private Set<Varietal> varietales;

    public Vino(String nombre, String imagenEtiqueta, int notaDeCata, double precioArs, String añada, Set<Maridaje> maridajes, Set<Varietal> varietales) {
        this.nombre = nombre;
        this.imagenEtiqueta = imagenEtiqueta;
        this.notaDeCata = notaDeCata;
        this.precioArs = precioArs;
        this.añada = añada;
        this.maridajes = maridajes;
        this.varietales = varietales;

        this.maridajes.forEach(m -> {
            m.addVino(this);
        });

        this.varietales.forEach(v -> {
            v.addVino(this);
        });

    }

    public Varietal crearVarietal(TipoUva tu, int porcComp, String nombre){
        return new Varietal("Descripcion " + nombre, porcComp, tu);
    }

    public Vino(String nombre, String imagenEtiqueta, int notaDeCata, double precioArs, String añada, Set<Maridaje> maridajes, TipoUva tipoUva, int porcComp) {
        this.nombre = nombre;
        this.imagenEtiqueta = imagenEtiqueta;
        this.notaDeCata = notaDeCata;
        this.precioArs = precioArs;
        this.añada = añada;
        this.maridajes = maridajes;
        this.varietales = new HashSet<>();
        var vari = crearVarietal(tipoUva, porcComp, nombre);
        this.varietales.add(vari);

        this.maridajes.forEach(m -> {
            m.addVino(this);
        });

        this.varietales.forEach(v -> {
            v.addVino(this);
        });

    }




    public Boolean sosVinoParaActualizar(String nombre){
        return  this.nombre.equals(nombre);
    }

    public Boolean sosEsteVino(String nom){
        return nom.equals(this.nombre);
    }

    public Vino() {
    }

    protected void addBodega(Bodega bodega){
        this.bodega = bodega;
    }

    @Override
    public String toString() {
        return "Vino{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", imagenEtiqueta='" + imagenEtiqueta + '\'' +
                ", notaDeCata=" + notaDeCata +
                ", precioArs=" + precioArs +
                ", añada='" + añada + '\'' +
                ", maridajes=" + maridajes +
                ", varietales=" + varietales +
                '}';
    }
}
