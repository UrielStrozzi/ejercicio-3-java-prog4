package com.example.ejercicionro3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(
    scanBasePackages = {"com.example.ejercicionro3", "com.dto"},
    exclude = {DataSourceAutoConfiguration.class}
)
public class Ejercicionro3Application {

	public static void main(String[] args) {
		SpringApplication.run(Ejercicionro3Application.class, args);
	}

}
