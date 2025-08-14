package demo;

import lombok.Getter;
import lombok.Setter;

public class VinosAPI {
    @Getter
    @Setter
    private String nomBodega;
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
    private String maridaje;
    @Getter
    @Setter
    private String tipoUva;
    @Getter
    @Setter
    private int porcComp;

    public VinosAPI(String nomBodega, String nombre, String imagenEtiqueta, int notaDeCata, double precioArs,
                    String añada, String maridaje, String tipoUva, int porcComp) {
        this.nomBodega = nomBodega;
        this.nombre = nombre;
        this.imagenEtiqueta = imagenEtiqueta;
        this.notaDeCata = notaDeCata;
        this.precioArs = precioArs;
        this.añada = añada;
        this.maridaje = maridaje;
        this.tipoUva = tipoUva;
        this.porcComp = porcComp;
    }

    @Override
    public String toString() {
        return "VinosAPI{" +
                "nomBodega='" + nomBodega + '\'' +
                ", nombre='" + nombre + '\'' +
                ", imagenEtiqueta='" + imagenEtiqueta + '\'' +
                ", notaDeCata=" + notaDeCata +
                ", precioArs=" + precioArs +
                ", añada='" + añada + '\'' +
                ", maridaje='" + maridaje + '\'' +
                ", tipoUva='" + tipoUva + '\'' +
                ", porcComp=" + porcComp +
                '}';
    }
}
