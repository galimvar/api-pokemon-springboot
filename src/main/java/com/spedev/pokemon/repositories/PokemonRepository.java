package com.spedev.pokemon.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spedev.pokemon.models.Pokemon;

public interface PokemonRepository extends JpaRepository<Pokemon, Integer> {
    Optional<Pokemon> findById(Integer id);
    List<Pokemon> findAll();
    List<Pokemon> findByTypeId(Integer typeId);
    List<Pokemon> findByNomLike(String nom);
    List<Pokemon> findByNomLikeAndTypeId(String nom, int typeId);
}