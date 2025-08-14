package demo.Services;

import demo.Modelo.Bodega;
import demo.Repositories.BodegaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class BodegasService {
    private final BodegaRepository bodegaRepository;

    public BodegasService(BodegaRepository bodegaRepository) {
        this.bodegaRepository = bodegaRepository;
    }

    public Bodega guardar(Bodega bod){return bodegaRepository.save(bod);}

    public List<Bodega> getAll(){
        return bodegaRepository.findAll();
    }

    public List<Bodega> getBodegasDesactualizadas(){

        List<Bodega> bodegas = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        for (Bodega b : getAll()) {
            LocalDateTime fechaUltimaActualizacion = LocalDateTime.parse(b.getFechaUltimaActualizacion(), formatter);
            if (fechaUltimaActualizacion.plusDays(b.getPeriodoActualizacion()).isBefore(LocalDateTime.now())) {
                bodegas.add(b);
            }
        }
        
        return bodegas;
    }
}
