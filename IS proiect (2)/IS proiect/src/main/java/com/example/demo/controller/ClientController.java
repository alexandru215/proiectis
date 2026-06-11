package com.example.demo.controller;

import com.example.demo.model.CategorieProdus;
import com.example.demo.model.Comanda;
import com.example.demo.model.Produs;
import com.example.demo.repository.ComandaRepository;
import com.example.demo.repository.ProdusRepository;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ClientController {

    private final ProdusRepository produsRepository;
    private final ComandaRepository comandaRepository;

    public ClientController(ProdusRepository produsRepository, ComandaRepository comandaRepository) {
        this.produsRepository = produsRepository;
        this.comandaRepository = comandaRepository;
    }

    public List<Produs> obtineProduseDupaCategorie(CategorieProdus categorie) {
        return produsRepository.findAll().stream()
                .filter(Produs::isDisponibil)
                .filter(p -> p.getCategorie() == categorie)
                .collect(Collectors.toList());
    }

    public void plaseazaComanda(List<Produs> produseCos) {
        if (produseCos == null || produseCos.isEmpty()) {
            throw new IllegalArgumentException("Coșul este gol!");
        }
        Comanda comandaNoua = new Comanda();
        comandaNoua.setProduse(produseCos);
        comandaRepository.save(comandaNoua);
    }
}