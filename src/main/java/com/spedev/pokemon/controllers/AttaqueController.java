package com.spedev.pokemon.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spedev.pokemon.models.Attaque;
import com.spedev.pokemon.services.AttaqueService;

@RestController
public class AttaqueController {
    private final AttaqueService service;

    public AttaqueController(AttaqueService service) {
        this.service = service;
    }

    @GetMapping("/attacks")
    public Map<String, List<Attaque>> attacks() {
        return Map.of("status", service.findAll());
    }
}
