package demo;

import demo.Modelo.*;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        try(
                var emf = Persistence.createEntityManagerFactory("persistence");
                var em = emf.createEntityManager();
                ){
            em.getTransaction().begin();
            var bodegas = em.createQuery("select b from Bodega b", Bodega.class).getResultList();
            em.getTransaction().commit();

            bodegas.forEach(System.out::println);

        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
