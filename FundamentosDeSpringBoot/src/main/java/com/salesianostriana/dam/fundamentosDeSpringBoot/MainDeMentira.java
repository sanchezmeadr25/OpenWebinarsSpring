package com.salesianostriana.dam.fundamentosDeSpringBoot;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.salesianostriana.dam.fundamentosDeSpringBoot.autowire.MiServicio;

import jakarta.annotation.PostConstruct;

@Component
public class MainDeMentira {
	
	@Autowired
	private ApplicationContext ctx;
	
	private MiServicio miServicio;
	@PostConstruct
	public void init() {
		/*for (String s : ctx.getBeanDefinitionNames()) {
			System.out.println("zzz "+s);
		}*/
		
		miServicio.ejecutar();
		
	}

}
