package com.spedev.pokemon.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.spedev.pokemon.models.Pokemon;
import com.spedev.pokemon.models.PokemonDetail;
import com.spedev.pokemon.models.Type;
import com.spedev.pokemon.repositories.PokemonRepository;
import com.spedev.pokemon.repositories.TypeRepository;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Service
public class PokemonService {
    private final PokemonRepository pokemonRepository;
    private final TypeService service;
    private final TypeRepository typeRepository;

    public PokemonService(PokemonRepository pokemonRepository, TypeService service) {
        this.pokemonRepository = pokemonRepository;
        this.service = service;
        this.typeRepository = new TypeRepository();
    }

    public Pokemon findById(int id) {
        Optional<Pokemon> pokemon = pokemonRepository.findById(id);
        if (!pokemon.isPresent()) {
            return null;
        }
        return pokemon.get();
    }

    public List<Pokemon> findAll() {
        return pokemonRepository.findAll();
    }

    public List<Pokemon> findByName(String nom) {
        return pokemonRepository.findByNomContainingIgnoreCase(nom);
    }

    public List<Pokemon> findByTypeId(int typeId) {
        return pokemonRepository.findByTypeId(typeId);
    }

    public List<Pokemon> findByNameAndTypeId(String nom, int typeId) {
        return pokemonRepository.findByNomContainingIgnoreCaseAndTypeId(nom, typeId);
    }

    public void create(Pokemon pokemon) {
        pokemonRepository.save(pokemon);
    }

    /*
     * POUR CHAQUE pokemon FAIRE
     * REGARDER son type
     * POUR CHAQUE TYPE EXISTANT
     * regarder si (le type du pokemon == type existant)
     * pokemonDetail ( pokemon , type )
     * 
     */

    public List<PokemonDetail> withDetails(List<Pokemon> pokemons) {
        List<PokemonDetail> pokemonsWithDetails = new ArrayList<>();
        for (Pokemon pokemon : pokemons) {
            int typePokemon = pokemon.getTypeId();
            List<Type> types = service.findAll();
            for (Type type : types) {
                if (typePokemon == type.getId()) {
                    pokemonsWithDetails.add(new PokemonDetail(pokemon, type));
                }
            }
        }

        return pokemonsWithDetails;
    }

    public boolean deletePokemon(String name) {
        Optional<Pokemon> pokemon = pokemonRepository.findByNomIgnoreCase(name);
        if (pokemon.isPresent()) {
            pokemonRepository.delete(pokemon.get());
            return true;
        } else {
            System.out.println("Le pokémon n'a pas été trouvé : Rien n'a été supprimé");
            return false;
        }
    }

    public boolean updatePokemon(Integer id, Pokemon updatedPokemon) {
        Optional<Pokemon> pokemon = pokemonRepository.findById(id);
        if (pokemon.isPresent()) {
            Pokemon pokemonToUpdate = pokemon.get();
            if (updatedPokemon.getNom() != null) {
                pokemonToUpdate.setNom(updatedPokemon.getNom());
            }
            if (updatedPokemon.getTypeId() != null) {
                pokemonToUpdate.setTypeId(updatedPokemon.getTypeId());
            }
            if (updatedPokemon.getCri() != null) {
                pokemonToUpdate.setCri(updatedPokemon.getCri());
            }
            if (updatedPokemon.getAttaques() != null) {
                pokemonToUpdate.setAttaques(updatedPokemon.getAttaques());

            }
            pokemonRepository.save(pokemonToUpdate);
            System.out.println("Le pokémon a bien été modifié.");
            return true;
        } else {
            System.out.println("Le pokémon n'a pas été trouvé : Rien n'a été modifié");
            return false;
        }
    }

}
