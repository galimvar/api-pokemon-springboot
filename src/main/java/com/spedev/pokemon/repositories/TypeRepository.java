package com.spedev.pokemon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spedev.pokemon.models.Type;

import java.util.List;
import java.util.Optional;

public interface TypeRepository extends JpaRepository<Type, Integer> {
    Optional<Type> findById(Integer id);
    List<Type> findAll();
}
