package com.example.todo_rest_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import com.example.todo_rest_api.model.Task;
import com.example.todo_rest_api.repository.TaskRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(TaskRepository taskRepository) {
		return args -> {
			taskRepository.save(new Task("Spring Boot lernen", false));
			taskRepository.save(new Task("Angular-Frontend einrichten", false));
		};
	}

}
