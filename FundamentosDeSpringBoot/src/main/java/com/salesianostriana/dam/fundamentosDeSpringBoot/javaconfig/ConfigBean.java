package com.salesianostriana.dam.fundamentosDeSpringBoot.javaconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigBean {

	@Bean
	public OtroBean otroBean() {
		return new OtroBean();
	}
}
