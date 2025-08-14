package demo.Mocks;

import demo.Modelo.*;
import demo.Repositories.VinoRepository;
import demo.VinosAPI;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class InterfazApiBodegas {

    private final VinoRepository vinoRepository;
    //private final TipoUvaRepository tipoUvaRepository;
    private List<VinosAPI> vinos = new ArrayList<>();
    public InterfazApiBodegas(VinoRepository vinoRepository) {
        this.vinoRepository = vinoRepository;

        // mockeamos un par de vinos
        vinos.add(new VinosAPI("Quinta do Noval","Un loco mas", "/img/unLocoMas.jpg",
                8, 11250.95, "2022", "Malbec con asado", "Malbec", 90));
        vinos.add(new VinosAPI( "Quinta do Noval","Chardonnay Reserva", "images/chardonnay.jpg", 7, 3650.55, "2024",
                "Chardonnay con langosta", "Chardonnay", 70));
        vinos.add(new VinosAPI("Shaw + Smith","Tempranillo Reserva", "images/tempranillo_reserva.jpg", 5, 5979.99, "2022",
                "Tempranillo con cordero", "Tempranillo", 80));
        vinos.add(new VinosAPI("Bodegas Torres","Malbec Reserva", "images/malbec_reserva.jpg", 10, 6699.99, "2022",
                "Malbec con queso azul", "Malbec", 80));
    }


    public Map<String, List<VinosAPI>> obtenerActualizacionVinos(List<Bodega> bods){
        Map<String, List<VinosAPI>> vinBod = new HashMap<>();
        bods.forEach(b -> {
            List<VinosAPI> vnAPI = new ArrayList<>();
            vinos.forEach(v -> {
                if (v.getNomBodega().equals(b.getNombre())){
                    vnAPI.add(v);
                }
            });
            vinBod.put(b.getNombre(), vnAPI);
        });
        return vinBod;
    }


}
