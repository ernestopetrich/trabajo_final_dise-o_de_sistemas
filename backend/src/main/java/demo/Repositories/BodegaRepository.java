package demo.Repositories;

import demo.Modelo.Bodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



public interface BodegaRepository extends JpaRepository<Bodega, Integer> {
    Bodega findByNombre(String n);
}
