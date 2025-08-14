package demo.Services;

import demo.Modelo.Bodega;
import demo.Modelo.Vino;
import jakarta.persistence.Persistence;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class VinosService {

    public Set<Vino> getVinosByBod(int idBod){
        try(var emf = Persistence.createEntityManagerFactory("persistence");
                var em = emf.createEntityManager();){
            em.getTransaction().begin();
            var bodega = em.find(Bodega.class, idBod);
            em.getTransaction().commit();

            return bodega.getVinos();

        }catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }
}
