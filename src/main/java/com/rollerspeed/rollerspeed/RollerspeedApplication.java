package com.rollerspeed.rollerspeed;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RollerspeedApplication {

	public static void main(String[] args) {
		// Carga el archivo .env (si existe) como propiedades del sistema,
		// para que application.properties pueda leer DB_PASSWORD, ADMIN_PASSWORD, etc.
		Dotenv.configure().ignoreIfMissing().systemProperties().load();

		SpringApplication.run(RollerspeedApplication.class, args);
		System.err.println("aplicacion cargada");
	}

}
