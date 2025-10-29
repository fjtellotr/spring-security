package pe.idat.BasicAutentificacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"pe.idat"})
@EntityScan(basePackages = {"pe.idat.model"})
@EnableJpaRepositories(basePackages = {"pe.idat.repository"})
public class BasicAutentificacionApplication {

	public static void main(String[] args) {
		SpringApplication.run(BasicAutentificacionApplication.class, args);
	}

}
