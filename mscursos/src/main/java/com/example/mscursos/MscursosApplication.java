package com.example.mscursos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication(exclude = {
        org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class
})
public class MscursosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MscursosApplication.class, args);
	}

	


}
