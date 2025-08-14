package demo.Modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "enofilos")
public class Enofilo {
    @Getter @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Getter @Setter
    @Column
    private String nombre;
    @Getter @Setter
    @Column
    private String apellido;
    @Getter @Setter
    @Column
    private String imagenPerfil;

    @Getter @Setter
    @OneToMany(mappedBy = "enofilo", fetch = FetchType.EAGER)
    private Set<Siguiendo> siguiendo;

    @Getter @Setter
    @OneToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id")
    private Usuario usuario;

    public Enofilo(String nombre, String apellido, String imagenPerfil) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.imagenPerfil = imagenPerfil;
        this.siguiendo = new HashSet<>();
    }

    public Enofilo() {}

    public boolean seguisABodega(Bodega bodega) {
        for (Siguiendo siguiendo : siguiendo) {
            if(siguiendo.sosDeBodega(bodega) && siguiendo.getFechaFin().equals("null")) {
                return true;
            }
        }
        return false;
    }

    public String getNombreUsuario(){
        return usuario.getNombre();
    }

    @Override
    public String toString() {
        return "Enofilo{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", imagenPerfil='" + imagenPerfil + '\'' +
                ", siguiendo=" + siguiendo +
                ", usuario=" + usuario +
                '}';
    }
}
