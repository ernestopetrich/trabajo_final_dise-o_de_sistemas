package demo.Modelo;

import demo.Mocks.InterfazApiBodegas;
import demo.Observador.IObserverNotificacionActualizacion;
import demo.Repositories.*;
import demo.Services.BodegasService;
import demo.Sujeto.ISujetoNotificacionActualizacion;
import demo.VinosAPI;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class GestorImportadorBodega implements ISujetoNotificacionActualizacion {

    private final BodegasService bodegasService;
    private final VinoRepository vinoRepository;
    private final List<Vino> vinosActualizados = new ArrayList<>();
    private List<Bodega> bodegasSeleccionadas = new ArrayList<>();
    public List<IObserverNotificacionActualizacion> observadores = new ArrayList<>();
    private List<Enofilo> enofilos = new ArrayList<>();
    List<VinosAPI> vinosMostrar = new ArrayList<>();
    Map<String, List<String>> usuarios = new HashMap<>();

    private final InterfazApiBodegas interfazApiBodegas;
    private final MaridajeRepository maridajeRepository;
    private final TipoUvaRepository tipoUvaRepository;
    private final EnofiloRepository enofiloRepository;
    private final NotificacionRepository notificacionRepository;

    public GestorImportadorBodega(BodegasService bodegasService, InterfazApiBodegas interfazApiBodegas,
                                  TipoUvaRepository tipoUvaRepository, MaridajeRepository maridajeRepository,
                                  VinoRepository vinoRepository, EnofiloRepository enofiloRepository, NotificacionRepository notificacionRepository) {
        this.maridajeRepository = maridajeRepository;
        this.tipoUvaRepository = tipoUvaRepository;
        this.vinoRepository = vinoRepository;
        this.bodegasService = bodegasService;
        this.interfazApiBodegas = interfazApiBodegas;
        this.enofiloRepository = enofiloRepository;
        this.enofilos.addAll(this.enofiloRepository.findAll());
        this.notificacionRepository = notificacionRepository;
    }


    public List<String> opcionImportarActualizacionVinos(){
        return buscarBodegasParaActualizar(getFechaHoraActual());
    }

    public List<String> buscarBodegasParaActualizar(LocalDateTime fechaHoraActual){

        List<String> bodegasDesactualizadas = new ArrayList<String>();
        List<Bodega> bodegas = bodegasService.getAll();
        for (Bodega bodega : bodegas) {

            if (bodega.estaParaActualizarNovedadesVino(fechaHoraActual)){
                bodegasDesactualizadas.add(bodega.getNombre());
            }

        }


        return bodegasDesactualizadas;

    }

    public LocalDateTime getFechaHoraActual(){

        return LocalDateTime.now();

    }

    public void tomarSeleccionBodega(List<String> nombreBodega){
        observadores.clear();
        List<Bodega> bods = new ArrayList<Bodega>();
        List<Bodega> bodegas = bodegasService.getAll();
        for (String nombre : nombreBodega) {
            for (Bodega bodega : bodegas) {
                if (bodega.getNombre().equals(nombre)){
                    bods.add(bodega);
                    System.out.println(bodega.getNombre());
                }
            }
        }
        bodegasSeleccionadas = bods;
        obtenerActualizacionVinosBodega(bods);
    }

    public void obtenerActualizacionVinosBodega(List<Bodega> bods){
        var vinBod = interfazApiBodegas.obtenerActualizacionVinos(bods);
        determinarVinosAActualizar(bods, vinBod);

    }

    public void determinarVinosAActualizar(List<Bodega> bods, Map<String, List<VinosAPI>> mapVin){
        Map<String, List<VinosAPI>> vinoBodAct = new HashMap<>();
        Map<String, List<VinosAPI>> vinoBodCrear = new HashMap<>();
        bods.forEach(b -> {
            List<VinosAPI> vinosAct = new ArrayList<>();
            List<VinosAPI> vinosCrear = new ArrayList<>();
            if (!mapVin.get(b.getNombre()).isEmpty()){
                mapVin.get(b.getNombre()).forEach(v -> {
                    if (b.getNombre().equals(v.getNomBodega())){
                        if(b.tenesEsteVino(v.getNombre())){
                            vinosAct.add(v);
                        }
                        else {
                            vinosCrear.add(v);
                        }
                    }
                });



            }
            vinoBodAct.put(b.getNombre(), vinosAct);
            vinoBodCrear.put(b.getNombre(), vinosCrear);
        });
/*
        System.out.println("quinta do noval crear");
        vinoBodCrear.get("Quinta do Noval").forEach(System.out::println);
        System.out.println("quinta do noval actualizar");
        vinoBodAct.get("Quinta do Noval").forEach(System.out::println);

        System.out.println("shaw + smith crear");
        vinoBodCrear.get("Shaw + Smith").forEach(System.out::println);
        System.out.println("shaw + smith actualizar");
        vinoBodAct.get("Shaw + Smith").forEach(System.out::println);*/
        actualizarOCrearVinos(bods, vinoBodCrear, vinoBodAct);
    }

    public void actualizarOCrearVinos(List<Bodega> bods, Map<String, List<VinosAPI>> vinCrear,
                                      Map<String, List<VinosAPI>> vinAct){
        vinosMostrar.clear();
        bods.forEach(b -> {
            if(!vinCrear.get(b.getNombre()).isEmpty()){
                var vinos = vinCrear.get(b.getNombre());
                vinos.forEach(v -> {
                    crearVino(b, v);
                    vinosMostrar.add(v);
                });

            }
            if (!vinAct.isEmpty()){
                var vinos = vinAct.get(b.getNombre());
                vinos.forEach(v -> {
                    actualizarCaracteristicasVinoExistente(b, v);
                    vinosMostrar.add(v);
                });
            }
        });

        buscarSeguidoresDeBodega();

    }

    public List<VinosAPI> mostrarResumenVinos(){
        return vinosMostrar;
    }

    //actualiza los vinos que deben ser actualizados
    public void actualizarCaracteristicasVinoExistente(Bodega b, VinosAPI v){
        List<Bodega> bodegas = bodegasService.getAll();
        bodegas.forEach(bod -> {
            if (bod.getNombre().equals(b.getNombre())){
                bod.actualizarDatosVino(v);
                bod.setFechaUltimaActualizacion(LocalDateTime.now());
                bodegasService.guardar(bod);
            }
        });





        /*System.out.println("--------------------- DATOS ACTUALIZADOS ------------------------");
        bodegas.forEach(bod -> {
            if (bod.getNombre().equals(b.getNombre())){
                bod.getVinos().forEach(System.out::println);
            }
        });*/


    }

    public void crearVino(Bodega b, VinosAPI vino){
        Set<Maridaje> maridaje = new HashSet<>();
        List<TipoUva> tipoUva = new ArrayList<>();
        List<Maridaje> maridajes = maridajeRepository.findAll();
        List<TipoUva> tipoUvas = tipoUvaRepository.findAll();
        List<Bodega> bods = bodegasService.getAll();


        maridajes.forEach(m -> {
            if(m.sosMaridaje(vino.getMaridaje())){
                maridaje.add(m);
            }
        });
        tipoUvas.forEach(t -> {
            if ( t.sosTipoUva(vino.getTipoUva())){
                tipoUva.add(t);
            }
        });
        var vinoNuevo = new Vino(vino.getNombre(), vino.getImagenEtiqueta(), vino.getNotaDeCata(),
                vino.getPrecioArs(), vino.getAñada(), maridaje, tipoUva.get(0), vino.getPorcComp());
        bods.forEach(bod -> {
            if (bod.getNombre().equals(b.getNombre())){
                bod.addVino(vinoNuevo);
                bod.setFechaUltimaActualizacion(LocalDateTime.now());
                vinoRepository.save(vinoNuevo);

            }
        });


        bods.forEach(bodega -> {
            if (bodega.getNombre().equals(b.getNombre())){
                bodega.getVinos().forEach(System.out::println);
            }
        });

    }

    public void buscarSeguidoresDeBodega(){
        usuarios.clear();
        for(Bodega bodega : bodegasSeleccionadas){
            List<String> usuarios1 = new ArrayList<>();
            for(Enofilo enofilo : enofilos){
                if(enofilo.seguisABodega(bodega)){
                    usuarios1.add(enofilo.getNombreUsuario());
                }
            }
            usuarios.put(bodega.getNombre(), usuarios1);
            usuarios1.forEach(System.out::println);
        }

        var interfazNotificacion = new InterfazNotificacionPush();
        suscribir(interfazNotificacion);
        notificar();


    }

    @Override
    public void suscribir(IObserverNotificacionActualizacion observer) {
        observadores.add(observer);
    }

    @Override
    public void quitar(IObserverNotificacionActualizacion observer) {
        observadores.remove(observer);
    }

    @Override
    public void notificar() {
        bodegasSeleccionadas.forEach(System.out::println);
        observadores.forEach(o -> {
            bodegasSeleccionadas.forEach(b -> {
                if (usuarios.containsKey(b.getNombre())){

                    usuarios.get(b.getNombre()).forEach(u -> {

                        StringBuilder sb = new StringBuilder();

                        vinosMostrar.forEach(v -> {

                            if (v.getNomBodega().equals(b.getNombre())) {

                                sb.append(v.getNombre()).append(", ");

                            }
                        });
                        o.notificarNovedadVinoParaBodega(u, b.getNombre(), String.valueOf(sb), LocalDateTime.now());
                        notificacionRepository.save(new Notificacion(b.getNombre(), String.valueOf(sb), u, LocalDateTime.now()));
                    });
                }
            });
        });
    }

}


