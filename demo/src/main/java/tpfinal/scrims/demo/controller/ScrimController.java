package tpfinal.scrims.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tpfinal.scrims.demo.domain.model.Scrim;
import tpfinal.scrims.demo.service.ScrimService.ScrimService;
import tpfinal.scrims.demo.view.CrearScrimDTO;


@RestController
@RequestMapping("/api/scrims")
public class ScrimController {
    @Autowired
    private  ScrimService service;
    @PostMapping
    public Scrim crearScrim(@RequestBody CrearScrimDTO scrim) {
        return service.crearScrim(scrim);
    }

    @PostMapping("/{id}/postulaciones")
    public void postular(@PathVariable int id, @RequestParam int userId, @RequestParam String rol) {
        service.postular(id, userId, rol);
    }
    @PostMapping("/{id}/confirmaciones")
    public void confirmar(@PathVariable int id, @RequestParam int userId) {
        service.confirmar(id, userId);
    }
    @PostMapping("/{id}/iniciar")
    public void iniciar(@PathVariable int id){ service.iniciar(id); }
    @PostMapping("/{id}/finalizar")
    public void finalizar(@PathVariable int id){ service.finalizar(id); }
    @PostMapping("/{id}/cancelar")
    public void cancelarPostulacion(@PathVariable int id, @RequestParam int userId) {
        service.cancelarPostulacion(id, userId);
    }
}

