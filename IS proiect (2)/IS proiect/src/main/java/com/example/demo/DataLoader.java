package com.example.demo;

import com.example.demo.model.Comanda;
import com.example.demo.model.Personal;
import com.example.demo.model.Produs;
import com.example.demo.model.StatusComanda;
import com.example.demo.model.CategorieProdus;
import com.example.demo.repository.ComandaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ComandaRepository comandaRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public DataLoader(ComandaRepository comandaRepository) {
        this.comandaRepository = comandaRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        List<Produs> produseExistente = entityManager.createQuery("SELECT p FROM Produs p", Produs.class).getResultList();

        if (produseExistente.isEmpty()) {
            creazaSiSalveazaProdus("Bruschete cu roșii", 18.0, CategorieProdus.APERITIV, "pâine prăjită, roșii proaspete, usturoi, busuioc, ulei de măsline", false, true);
            creazaSiSalveazaProdus("Bruschete cu pesto", 19.5, CategorieProdus.APERITIV, "pâine prăjită, sos pesto genovese, muguri de pin, parmezan", false, true);
            creazaSiSalveazaProdus("Bruschete cu somon", 26.0, CategorieProdus.APERITIV, "pâine prăjită, cremă de brânză, somon afumat, mărar, lămâie", false, false);

            creazaSiSalveazaProdus("Supă cremă de roșii", 22.0, CategorieProdus.FEL_PRINCIPAL, "roșii pasate, crutoane, smântână lichidă, busuioc", false, true);
            creazaSiSalveazaProdus("Ciorbă de burtă", 25.0, CategorieProdus.FEL_PRINCIPAL, "burtă de vită, smântână, ouă, usturoi, oțet", false, false);
            creazaSiSalveazaProdus("Șnițel de pui în crustă de panko", 34.0, CategorieProdus.FEL_PRINCIPAL, "piept de pui, ou, făină, pesmet panko, condimente", false, false);
            creazaSiSalveazaProdus("Aripioare de pui picante", 32.0, CategorieProdus.FEL_PRINCIPAL, "aripioare de pui, sos chili, usturoi, miere", true, false);
            creazaSiSalveazaProdus("Burger Vegetarian", 38.0, CategorieProdus.FEL_PRINCIPAL, "chiftea din năut și mazăre, chiflă, sos vegan, salată, roșii", false, true);
            creazaSiSalveazaProdus("Cartofi prăjiți cu ierburi aromatice", 12.0, CategorieProdus.FEL_PRINCIPAL, "cartofi proaspeți, ulei, rozmarin, sare", false, true);

            creazaSiSalveazaProdus("Apă plată", 8.5, CategorieProdus.BAUTURA_NESPIRTOASA, "apă izvor naturală oligominerală", false, true);
            creazaSiSalveazaProdus("Apă minerală", 8.5, CategorieProdus.BAUTURA_NESPIRTOASA, "apă minerală naturală carbogazoasă", false, true);
            creazaSiSalveazaProdus("Limonadă clasică", 14.0, CategorieProdus.BAUTURA_NESPIRTOASA, "suc proaspăt de lămâie, apă, miere/zahăr, mentă", false, true);

            creazaSiSalveazaProdus("Whiskey Scotch", 22.0, CategorieProdus.BAUTURA_SPIRTOASA, "distilat de cereale maturat în butoaie de stejar", false, true);
            creazaSiSalveazaProdus("Cocktail Margarita", 28.0, CategorieProdus.BAUTURA_SPIRTOASA, "tequila, triplu sec, suc de lime, sare pe margine", false, true);

            System.out.println("Meniul complet a fost încărcat cu succes în baza de date!");
        }

        List<Personal> personalExistent = entityManager.createQuery("SELECT p FROM Personal p", Personal.class).getResultList();

        if (personalExistent.isEmpty()) {
            entityManager.persist(new Personal("personal", "personal123"));
            System.out.println("Cont implicit de personal creat: username=personal, parola=personal123");
        }
    }

    private void creazaSiSalveazaProdus(String nume, double pret, CategorieProdus cat, String ingrediente, boolean picant, boolean veg) {
        Produs p = new Produs();
        p.setNume(nume);
        p.setPret(pret);
        p.setCategorie(cat);
        p.setIngrediente(ingrediente);
        p.setPicant(picant);
        p.setVegetarian(veg);
        p.setDisponibil(true);
        entityManager.persist(p);
    }
}
