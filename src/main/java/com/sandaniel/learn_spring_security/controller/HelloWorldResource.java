package com.sandaniel.learn_spring_security.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sandaniel.learn_spring_security.dto.TodoDTO;



@RestController
@RequestMapping("/api")
public class HelloWorldResource {
	
	private Logger logger = LoggerFactory.getLogger(getClass());
	
	private static final List<TodoDTO> TODOS_LIST = List.of(new TodoDTO("Daniel", "Learn AWS"), 
			new TodoDTO("Daniel", "Get AWS Certified"));
	
	@GetMapping("/todos")
	public List<TodoDTO> retrieveAllTodos() {
		return TODOS_LIST;
	
	}
	
	
	@GetMapping("/users/{username}/todos")
	public TodoDTO retrieveTodoForSpecificUser(@PathVariable String username) {
		return TODOS_LIST.get(0);
		
	}
	
	@PostMapping("/users/{username}/todos")
	public void createTodoForSpecificUser (@PathVariable String username, @RequestBody TodoDTO todo) {
		logger.info("Create {} for {}",todo, username);
		
	}
	
}