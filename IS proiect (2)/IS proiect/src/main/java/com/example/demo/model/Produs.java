package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "produse")
public class Produs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nume;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategorieProdus categorie;

    @Column(nullable = false)
    private double pret;

    private boolean disponibil = true;

    @Column(columnDefinition = "TEXT")
    private String ingrediente;

    private boolean isPicant;
    private boolean isVegetarian;

    public Produs() {}


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNume() { // <-- Aceasta este metoda pe care o căuta eroarea ta!
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public CategorieProdus getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieProdus categorie) {
        this.categorie = categorie;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public boolean isDisponibil() {
        return disponibil;
    }

    public void setDisponibil(boolean disponibil) {
        this.disponibil = disponibil;
    }

    public String getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(String ingrediente) {
        this.ingrediente = ingrediente;
    }

    public boolean isPicant() {
        return isPicant;
    }

    public void setPicant(boolean picant) {
        this.isPicant = picant;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        this.isVegetarian = vegetarian;
    }
}