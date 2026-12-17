package com.spedev.pokemon.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spedev.pokemon.models.Attaque;

public interface AttaqueRepository extends JpaRepository<Attaque, Integer> {
    Optional<Attaque> findById(Integer id);
    List<Attaque> findByNomIn(List<String> noms);
}
