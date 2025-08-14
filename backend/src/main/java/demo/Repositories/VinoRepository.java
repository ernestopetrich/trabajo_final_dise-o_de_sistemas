package demo.Repositories;

import demo.Modelo.Vino;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VinoRepository extends JpaRepository<Vino, Integer> {

    @Query("select v " +
            "from Vino v " +
            "where v.bodega.nombre = ?1")
    public List<Vino> findByBodegaNombre(String nom);

    @Query("select v  " +
            "from Vino v " +
            "where v.bodega.id = ?1 ")
    List<Vino> findByIdBodega(int id);
}
