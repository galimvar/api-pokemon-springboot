package com.spedev.pokemon.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spedev.pokemon.models.Pokemon;
import com.spedev.pokemon.services.PokemonService;

import jakarta.websocket.server.PathParam;

@RestController
public class PokemonController {
    private PokemonService service;

    public PokemonController(PokemonService service) {
        this.service = service;
    }

    // pokemon?name=pikachu
    // pokemon?type=electrique
    @GetMapping("/pokemon/")
    public ResponseEntity<?> pokemon(@RequestParam(required = false) String name,
            @RequestParam(required = false) Integer typeId, @RequestParam(required = false) String attaque) {
        
        
        List<Pokemon> map = new ArrayList<>();
        if (name != null && typeId == null) {
            map = service.findByName(name);
        } else if (name == null && typeId != null) {
            map = service.findByTypeId(typeId);
        } else if (name != null && typeId != null) {
            map = service.findByNameAndTypeId(name, typeId);
        } else {

            map = service.findAll();
        }
        if (map.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Pokemon introuvable"));
        }
        return ResponseEntity.ok(map);

    }

    @GetMapping("/pokemon/{id}")
    public ResponseEntity<Object> pokemon(@PathVariable Integer id){
        if(id == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Pokemon introuvable"));
        }

        Pokemon pokemon = service.findById(id);
        if(pokemon == null){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Pokemon introuvable"));
        }
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping("/pokemon/")
    public ResponseEntity<Pokemon> createPokemon(@RequestBody Pokemon pokemon) {
        service.create(pokemon);
        return ResponseEntity.status(HttpStatus.CREATED).body(pokemon);
    }

    @PatchMapping("/pokemon/{id}")
    public ResponseEntity<?> updatePokemon(
            @PathVariable Integer id,
            @RequestBody Pokemon updatedPokemon) {

        if (service.updatePokemon(id, updatedPokemon)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Pokemon " + id + " introuvable"));
    }

    @DeleteMapping("/pokemon/{name}")
    public ResponseEntity<?> deletePokemon(@PathVariable String name) {
        if (service.deletePokemon(name)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Pokemon " + name + " introuvable"));
    }
}
