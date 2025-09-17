package co.edu.udem.ejemplodockercompose;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(
        scanBasePackages = {
                "co.edu.udem.ejemplodockercompose",
                // agrega paquetes externos si los tienes:
                "co.edu.udem.otro.paquete"
        }
)
@EnableJpaRepositories(basePackages = {
        "co.edu.udem.ejemplodockercompose.repository",
        // agrega repos externos si aplica:
        "co.edu.udem.otro.paquete.repository"
})
@EntityScan(basePackages = {
        "co.edu.udem.ejemplodockercompose.model",
        // agrega entidades externas si aplica:
        "co.edu.udem.otro.paquete.model"
})
public class EjemploDockerCompose {
    public static void main(String[] args) {
        SpringApplication.run(EjemploDockerCompose.class, args);
    }
}