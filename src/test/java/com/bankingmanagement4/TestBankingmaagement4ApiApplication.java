package com.bankingmanagement4;

import org.springframework.boot.SpringApplication;

public class TestBankingmaagement4ApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(Bankingmaagement4ApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
