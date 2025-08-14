package demo.Repositories;

import demo.Modelo.TipoUva;
import demo.Modelo.Varietal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface TipoUvaRepository extends JpaRepository<TipoUva, Integer> {

}
