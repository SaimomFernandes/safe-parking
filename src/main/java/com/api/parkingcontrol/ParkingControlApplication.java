package com.api.parkingcontrol;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ParkingControlApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParkingControlApplication.class, args);

		System.out.println(new BCryptPasswordEncoder().encode("kin20"));//tranforma senha em encode para ser salvo no banco de dados, e depois comparada com a senha digitada pelo usuario para autenticação

	}

	@GetMapping("/")
	public String index(){
		return "Olá Mundo!";
	}
}
