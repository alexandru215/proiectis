package com.example.demo.controller;

import com.example.demo.model.CategorieProdus;
import com.example.demo.model.Personal;
import com.example.demo.model.Produs;
import com.example.demo.repository.ComandaRepository;
import com.example.demo.repository.PersonalRepository;
import com.example.demo.repository.ProdusRepository;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ManagerController {

    public static final String EMAIL_MANAGER = "admin@restaurant.null";
    public static final String PAROLA_MANAGER = "adminRestaurantMagic12";

    private final ProdusRepository produsRepository;
    private final PersonalRepository personalRepository;
    private final ComandaRepository comandaRepository;

    public ManagerController(ProdusRepository produsRepository,
                             PersonalRepository personalRepository,
                             ComandaRepository comandaRepository) {
        this.produsRepository = produsRepository;
        this.personalRepository = personalRepository;
        this.comandaRepository = comandaRepository;
    }

    public boolean autentificare(String email, String parola) {
        return EMAIL_MANAGER.equals(email) && PAROLA_MANAGER.equals(parola);
    }

    public List<Produs> obtineToateProdusele() {
        return produsRepository.findAll();
    }

    public Produs adaugaProdus(String nume, double pret, CategorieProdus categorie,
                               String ingrediente, boolean picant, boolean vegetarian) {
        valideazaDateProdus(nume, pret, categorie);

        Produs produs = new Produs();
        produs.setNume(nume.trim());
        produs.setPret(pret);
        produs.setCategorie(categorie);
        produs.setIngrediente(ingrediente);
        produs.setPicant(picant);
        produs.setVegetarian(vegetarian);
        produs.setDisponibil(true);
        return produsRepository.save(produs);
    }

    public void modificaProdus(Long idProdus, String numeNou, double pretNou, CategorieProdus categorieNoua,
                               String ingredienteNoi, boolean picant, boolean vegetarian) {
        Produs produs = produsRepository.findById(idProdus)
                .orElseThrow(() -> new IllegalArgumentException("Produsul nu există în baza de date!"));

        valideazaDateProdus(numeNou, pretNou, categorieNoua);

        produs.setNume(numeNou.trim());
        produs.setPret(pretNou);
        produs.setCategorie(categorieNoua);
        produs.setIngrediente(ingredienteNoi);
        produs.setPicant(picant);
        produs.setVegetarian(vegetarian);
        produsRepository.save(produs);
    }

    public void stergeProdus(Long idProdus) {
        Produs produs = produsRepository.findById(idProdus)
                .orElseThrow(() -> new IllegalArgumentException("Produsul nu există în baza de date!"));

        boolean apareInComenzi = comandaRepository.findAll().stream()
                .anyMatch(comanda -> comanda.getProduse().stream()
                        .anyMatch(p -> p.getId().equals(idProdus)));

        if (apareInComenzi) {
            throw new IllegalArgumentException("Produsul \"" + produs.getNume()
                    + "\" nu poate fi șters: face parte din comenzi existente!\n"
                    + "Personalul îl poate marca în schimb ca indisponibil.");
        }

        produsRepository.deleteById(idProdus);
    }

    private void valideazaDateProdus(String nume, double pret, CategorieProdus categorie) {
        if (nume == null || nume.trim().isEmpty()) {
            throw new IllegalArgumentException("Numele produsului este obligatoriu!");
        }
        if (pret <= 0) {
            throw new IllegalArgumentException("Prețul trebuie să fie un număr pozitiv!");
        }
        if (categorie == null) {
            throw new IllegalArgumentException("Categoria produsului este obligatorie!");
        }
    }

    public List<Personal> obtinePersonal() {
        return personalRepository.findAll();
    }

    public Personal adaugaPersonal(String username, String parola) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username-ul angajatului este obligatoriu!");
        }
        if (parola == null || parola.trim().isEmpty()) {
            throw new IllegalArgumentException("Parola angajatului este obligatorie!");
        }
        if (personalRepository.existsByUsername(username.trim())) {
            throw new IllegalArgumentException("Există deja un angajat cu acest username!");
        }
        return personalRepository.save(new Personal(username.trim(), parola));
    }

    public void stergePersonal(Long idPersonal) {
        Personal angajat = personalRepository.findById(idPersonal)
                .orElseThrow(() -> new IllegalArgumentException("Angajatul nu există în baza de date!"));

        personalRepository.deleteById(angajat.getId());
    }
}
