package demo.Modelo;

import demo.VinosAPI;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@Controller
@RequestMapping("/pantalla")
public class PantallaImportadorBodega {
    private final GestorImportadorBodega importadorBodega;

    public PantallaImportadorBodega(GestorImportadorBodega importadorBodega) {
        this.importadorBodega = importadorBodega;
    }

    @RequestMapping("/index.html")
    public String indexHTML(){
        return habilitarPantalla("index.html");
    }

    @RequestMapping("/importarActualizacionVinos")
    public String opcionImportarActualizacionVinos(){
        return habilitarPantalla("bodegasDesactualizadas.html");
    }

    @RequestMapping("/pantallaResumenVinos")
    public String mostrarPantallaResumenVinosImportados(){
        return habilitarPantalla("resumenVinos.html");
    }

    @PostMapping("/tomarSeleccionBodega")
    public ResponseEntity<String> tomarSeleccionBodega(@RequestBody List<String> bodegasSeleccionadas){
        if (!bodegasSeleccionadas.isEmpty()){
            importadorBodega.tomarSeleccionBodega(bodegasSeleccionadas);
            return ResponseEntity.ok("Recibido");
        }
        return ResponseEntity.ok("Recibido");
    }

    public String habilitarPantalla(String htmlFile){
        return "redirect:http://127.0.0.1:5500/" + htmlFile;
    }


    @RequestMapping("/mostrarBodegasParaActualizar")
    @GetMapping
    public ResponseEntity<List<String>> mostrarBodegasParaActualizar(){
        return ResponseEntity.ok(importadorBodega.opcionImportarActualizacionVinos());
    }

    @GetMapping("/mostrarResumenVinosImportados")
    public ResponseEntity<List<VinosAPI>> mostrarResumenVinosImportados(){
        return ResponseEntity.ok(importadorBodega.mostrarResumenVinos());
    }



}
