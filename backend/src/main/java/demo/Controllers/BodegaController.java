package demo.Controllers;

import demo.Modelo.Bodega;
import demo.Services.BodegasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;




@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/bodegas")
public class BodegaController {
    /*private final BodegasService service;
    @Autowired
    public BodegaController(BodegasService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Bodega>> getAllBodegas() {
        var v = service.getAll();
        v.forEach(System.out::println);
        return ResponseEntity.ok(v);
    }

    @RequestMapping("/desactualizadas")
    @GetMapping
    public ResponseEntity<List<Bodega>> getDesactualizadas() {
        var v = service.getBodegasDesactualizadas();
        v.forEach(System.out::println);
        return ResponseEntity.ok(v);
    }*/
}
