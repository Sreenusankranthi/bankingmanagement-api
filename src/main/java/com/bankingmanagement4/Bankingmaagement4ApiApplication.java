package com.bankingmanagement4;

import lombok.extern.log4j.Log4j2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@Log4j2
@SpringBootApplication
public class Bankingmaagement4ApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(Bankingmaagement4ApiApplication.class, args);
		log.info("#### Application has been started ####");

	}

}
