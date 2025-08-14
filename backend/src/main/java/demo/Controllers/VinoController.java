package demo.Controllers;

import demo.Modelo.Vino;
import demo.Services.VinosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/vinos")
public class VinoController {
    private final VinosService service;
    @Autowired
    public VinoController(VinosService service) {
        this.service = service;
    }
    @GetMapping("/{idBod}")
    public Set<Vino> findVinoByIdBod(@PathVariable("idBod") int idBod) {
        return service.getVinosByBod(idBod);
    }
}
