package com.agatha.proj.servicies;

import java.util.List;

import org.springframework.stereotype.Service;

import com.agatha.proj.entities.Animal;
import com.agatha.proj.repositories.AnimalRepository;

@Service
public class AnimalService {
	
		
		private AnimalRepository animalRepository;
		
		public AnimalService(AnimalRepository animalRepository) {
			this.animalRepository = animalRepository;
		}
		
		public Animal salvarAnimal(Animal animal) {
			return animalRepository.save(animal);
		}
		
		public Animal buscarPorId(Long id) {
			return animalRepository.findById(id).orElse(null);
		}
		
		public List<Animal> listarAnimais(){
			return animalRepository.findAll();
		}
		
		public void deletarAnimal(Long id) {
			animalRepository.deleteById(id);;
		}

}

