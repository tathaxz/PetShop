package com.agatha.proj.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agatha.proj.entities.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long> {

}
