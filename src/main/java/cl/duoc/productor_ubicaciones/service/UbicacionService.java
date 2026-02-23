package cl.duoc.productor_ubicaciones.service;

import cl.duoc.productor_ubicaciones.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class UbicacionService {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    private final String TOPIC = "ubicaciones_vehiculos";
    private final Random random = new Random();

    // Se ejecuta automáticamente cada 1000 milisegundos (1 segundo)
    @Scheduled(fixedRate = 1000)
    public void generarUbicacionAutomatica() {
        // Generamos datos simulados para un bus
        String[] buses = {"BUS-001", "BUS-002", "BUS-003"};
        String busSeleccionado = buses[random.nextInt(buses.length)];
        
        // Coordenadas simuladas cerca de Santiago
        double lat = -33.4489 + (random.nextDouble() * 0.01);
        double lng = -70.6693 + (random.nextDouble() * 0.01);
        
        Ubicacion ubicacion = new Ubicacion(busSeleccionado, lat, lng, System.currentTimeMillis());
        
        kafkaTemplate.send(TOPIC, ubicacion);
        System.out.println("Cron - Ubicación enviada: " + ubicacion);
    }

    // Método para envío manual (para usar con el Controller)
    public void enviarUbicacionManual(Ubicacion ubicacion) {
        ubicacion.setTimestamp(System.currentTimeMillis());
        kafkaTemplate.send(TOPIC, ubicacion);
        System.out.println("Manual - Ubicación enviada: " + ubicacion);
    }
}