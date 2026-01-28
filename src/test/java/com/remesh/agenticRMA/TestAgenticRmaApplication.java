package com.remesh.agenticRMA;

import org.springframework.boot.SpringApplication;

public class TestAgenticRmaApplication {

	public static void main(String[] args) {
		SpringApplication.from(AgenticRmaApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
