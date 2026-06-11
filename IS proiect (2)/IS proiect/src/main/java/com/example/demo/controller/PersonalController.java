package com.example.demo.controller;

import com.example.demo.model.Comanda;
import com.example.demo.model.Personal;
import com.example.demo.model.StatusComanda;
import com.example.demo.repository.ComandaRepository;
import com.example.demo.repository.PersonalRepository;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class PersonalController {

    private final ComandaRepository comandaRepository;
    private final PersonalRepository personalRepository;

    public PersonalController(ComandaRepository comandaRepository, PersonalRepository personalRepository) {
        this.comandaRepository = comandaRepository;
        this.personalRepository = personalRepository;
    }

    public Personal autentificare(String username, String parola) {
        if (username == null || parola == null) {
            return null;
        }
        return personalRepository.findByUsername(username.trim())
                .filter(angajat -> angajat.getParola().equals(parola))
                .orElse(null);
    }

    public List<Comanda> obtineComenziActive() {
        return comandaRepository.findByStatusNot(StatusComanda.SERVITA);
    }

    public void preiaComanda(Long idComanda, int minute) {
        comandaRepository.findById(idComanda).ifPresent(comanda -> {
            comanda.setStatus(StatusComanda.PREPARARE);
            comanda.setTimpEstimat(minute);
            comandaRepository.save(comanda);
        });
    }

    public String proceseazaPlata(Long idComanda, String tipPlata) {
        Comanda comanda = comandaRepository.findById(idComanda)
                .orElseThrow(() -> new IllegalArgumentException("Comanda nu exista"));

        comanda.setStatus(StatusComanda.SERVITA);
        comanda.setTipPlata(tipPlata);

        String nrChitanta = "CH-" + System.currentTimeMillis();
        comanda.setNumarChitanta(nrChitanta);

        comandaRepository.save(comanda);
        return nrChitanta;
    }
}
