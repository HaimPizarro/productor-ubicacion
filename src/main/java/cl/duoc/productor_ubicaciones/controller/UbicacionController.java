package cl.duoc.productor_ubicaciones.controller;

import cl.duoc.productor_ubicaciones.model.*;
import cl.duoc.productor_ubicaciones.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ubicaciones")
public class UbicacionController {

    @Autowired
    private UbicacionService ubicacionService;

    @PostMapping
    public ResponseEntity<String> publicarUbicacionManual(@RequestBody Ubicacion ubicacion) {
        ubicacionService.enviarUbicacionManual(ubicacion);
        return ResponseEntity.ok("Ubicación enviada a Kafka exitosamente");
    }
}