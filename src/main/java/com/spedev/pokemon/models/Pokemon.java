package com.spedev.pokemon.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pokemon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private Integer typeId;
    private String cri;
    private List<String> attaques;

    protected Pokemon(){

    }
    
    public Pokemon(String nom, Integer typeId, String cri, List<String> attaques) {
        this.nom = nom;
        this.typeId = typeId;
        this.cri = cri;
        this.attaques = attaques;
    }


    public String getNom() {
        return nom;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }


    public Integer getTypeId() {
        return typeId;
    }


    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }


    public String getCri() {
        return cri;
    }


    public void setCri(String cri) {
        this.cri = cri;
    }


    public List<String> getAttaques() {
        return attaques;
    }


    public void setAttaques(List<String> attaques) {
        this.attaques = attaques;
    }


    public String describe() {
        return this.cri + " !!!! Un " + this.nom + " sauvage apparaît !";
    }

    
}
