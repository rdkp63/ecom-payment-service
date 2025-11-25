package com.rdkp63.ecom_payment_services;

import org.springframework.boot.SpringApplication;

public class TestEcomPaymentServicesApplication {

	public static void main(String[] args) {
		SpringApplication.from(EcomPaymentServicesApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
