package cl.duoc.productor_ubicaciones.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
    
    // Asegura que el tópico exista
    @Bean
    public NewTopic ubicacionesTopic() {
        return TopicBuilder.name("ubicaciones_vehiculos")
                .partitions(3)
                .replicas(3)
                .build();
    }
}