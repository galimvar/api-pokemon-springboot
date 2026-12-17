package com.spedev.pokemon.services;

import java.util.List;

import com.spedev.pokemon.repositories.PokemonRepository;
import org.springframework.stereotype.Service;

import com.spedev.pokemon.models.Attaque;
import com.spedev.pokemon.repositories.AttaqueRepository;

@Service
public class AttaqueService {
    private final AttaqueRepository attaqueRepository;
    private final PokemonRepository pokemonRepository;

    public AttaqueService(AttaqueRepository attaqueRepository, PokemonRepository pokemonRepository) {
        this.attaqueRepository = attaqueRepository;
        this.pokemonRepository = pokemonRepository;
    }

    public List<Attaque> findAll() {
        return attaqueRepository.findAll();
    }

    public List<Attaque> findByPokemonId(Integer id) {
        // 1. je cherche le pokémon
        var pokemon = pokemonRepository.findById(id).orElseThrow();
        // 2. je cherche les attaques qui portent ces noms
        return attaqueRepository.findByNomIn(pokemon.getAttaques());
    }
}