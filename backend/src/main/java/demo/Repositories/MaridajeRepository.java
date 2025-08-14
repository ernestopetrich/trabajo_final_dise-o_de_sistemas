package demo.Repositories;

import demo.Modelo.Maridaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface MaridajeRepository extends JpaRepository<Maridaje, Integer> {

    @Query("select m " +
            "from Maridaje m " +
            "where m.vino.id = ?1")
    Set<Maridaje> findByVinoId(int id);
}
