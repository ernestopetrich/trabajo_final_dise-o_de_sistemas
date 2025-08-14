package demo.Repositories;

import demo.Modelo.Enofilo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnofiloRepository  extends JpaRepository<Enofilo, Integer> {
    Enofilo findByNombre(String nome);
}
