package com.agatha.proj.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agatha.proj.entities.Animal;
import com.agatha.proj.servicies.AnimalService;


@RestController
@RequestMapping("/animal")
public class AnimalController {
	
private final AnimalService animalService;
	
	public AnimalController(AnimalService animalService) {
		this.animalService = animalService;
	}
	
	@GetMapping("/{idAnimal}")
	public Animal bsucarAnimalPorId(@PathVariable Long id) {
		return animalService.buscarPorId(id);
	}
	
	@PostMapping("/salvar")
	public Animal cadastrarAnimal(@RequestBody Animal animal) {
		return animalService.salvarAnimal(animal);
	}
	
	@GetMapping("/listar")
	public List<Animal> listarTodosAnimais(){
		return animalService.listarAnimais();
	}
	
	@DeleteMapping("/deletar")
	public void deletarAnimal(@PathVariable Long id) {
		animalService.buscarPorId(id);
	}
	
	

}


